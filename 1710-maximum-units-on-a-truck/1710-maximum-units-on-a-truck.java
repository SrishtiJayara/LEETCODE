class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        int[] arr = new int[1001];
        for(int i=0;i<boxTypes.length;i++){
            arr[boxTypes[i][1]] += boxTypes[i][0];
        }
        int ans = 0;
        for(int i=1000;i>=1;i--){
            if(arr[i] > 0){
                int a = Math.min(arr[i], truckSize);
                ans += a * i;
                truckSize -= a;
            }
            if(truckSize == 0){
                break;
            }
        }
        return ans;
    }
}