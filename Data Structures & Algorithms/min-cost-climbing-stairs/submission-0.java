class Solution {
    public int minCostClimbingStairs(int[] cost) {
        if(cost.length == 1) { return cost[1]; }
        if(cost.length == 2) { return Math.min(cost[0],cost[1]);}




        int[] totals = new int[cost.length];

        totals[0] = cost[0];
        totals[1] = cost[1];
        
        for(int i = 2; i < cost.length; i++){
            totals[i] = cost[i] + Math.min(totals[i-1], totals[i-2]);
        }
    return Math.min(totals[cost.length - 1], totals[cost.length - 2]);




















    }
}
