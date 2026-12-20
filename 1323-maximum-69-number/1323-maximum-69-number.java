class Solution {
    public int maximum69Number (int num) {
        String s=String.valueOf(num);
        int[] arr=new int[s.length()];
        for(int i=0;i<s.length();i++){
            arr[i]=s.charAt(i)-'0';
        }
        for(int j=0;j<arr.length;j++){
            if(arr[j]==6){
                arr[j]=9;
                break;
            }
        }
        int ans=0;
        for(int k=0;k<arr.length;k++){
            ans=ans*10+arr[k];
        }
        return ans;
    }
}