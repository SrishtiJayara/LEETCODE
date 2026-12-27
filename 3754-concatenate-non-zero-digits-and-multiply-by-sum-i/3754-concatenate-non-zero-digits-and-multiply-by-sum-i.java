class Solution {
    public long sumAndMultiply(int n) {
        String a=Integer.toString(n);
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<a.length();i++){
            if(a.charAt(i)!='0'){
                list.add(a.charAt(i)-'0');
            }
        }
        int sum=0;
        for(int j=0;j<list.size();j++){
            sum=sum+list.get(j);
        }
        long num = 0;
        for(int i = 0; i < list.size(); i++) {
            num = num * 10 + list.get(i);
        }
        return num*sum; 
    }
}