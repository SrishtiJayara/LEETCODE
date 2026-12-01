class Solution {
    public int[] minCosts(int[] cost) {
        int a=cost[0];;
        for(int i=0;i<cost.length;i++){
            if(a>cost[i]){
                a=cost[i];
            }
            cost[i]=a;
        }
        return cost;
    }
}