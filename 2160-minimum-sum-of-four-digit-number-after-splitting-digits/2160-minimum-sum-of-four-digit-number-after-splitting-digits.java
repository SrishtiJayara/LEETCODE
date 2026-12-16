class Solution {
    public int minimumSum(int num) {
        ArrayList<Integer> list=new ArrayList<>();
        while(num>0){
            int a=num%10;
            list.add(a);
            num=num/10;
        }
        Collections.sort(list);
        int num1=list.get(0)*10+list.get(2);
        int num2=list.get(1)*10+list.get(3);
        return num1+num2;
    }
}