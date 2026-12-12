
class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int[] arr = nums.clone();

        for(int t=0; t<k; t++){
            for(int i=0; i<nums.length; i++){

                if(i>0 && nums[i]>nums[i-1]){
                    arr[i]=arr[i]+1;
                }

                if(i<nums.length-1 && nums[i]<=nums[i+1]){
                    arr[i]=arr[i]-1;
                }
            }
            nums=arr.clone();
        }
        return nums;
    }
}
