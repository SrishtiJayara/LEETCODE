class Solution {
    public boolean validMountainArray(int[] arr) {
        if(arr.length<3){
            return false;
        }

        int i=0;
        boolean a1=false;
        boolean a2=false;

        for(int j=0;j<arr.length-1;j++){
            if(arr[j]<arr[j+1]){
                i++;
                a1=true;
            }
            else{
                break;
            }
        }

        if(i==0 || i==arr.length-1){
            return false;
        }

        for(int k=i;k<arr.length-1;k++){
            if(arr[k]>arr[k+1]){
                a2=true;
            }
            else{
                return false;
            }
        }

        return a1 && a2;
    }
}