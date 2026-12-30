class Solution {
    public int largestInteger(int n, int s) {
        if(s==0){
            return 0;
        }
        if(s>9*n){
            return -1;
        }
        StringBuilder arr=new StringBuilder();
        while(s>=9){
            arr.append(9);
            s=s-9;
            n--;
        }
        if(s>0){
            arr.append(s);
            n--;
        }
        while(n>0){
            arr.append(0);
            n--;
        }
        int num = Integer.parseInt(arr.toString());
        return num;
    }
}