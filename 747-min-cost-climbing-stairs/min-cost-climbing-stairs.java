class Solution {
    public int helper(int[] cost, int i, int[] dp){
        if(i==0) return dp[i]= cost[0];
        if(i==1) return dp[i]=cost[1];
        if(dp[i]!= -1) return dp[i];
        return dp[i]=cost[i]+ Math.min(
            helper(cost,i-1, dp),helper(cost, i-2,dp) );
    }
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        return Math.min(
            helper(cost, n - 1,dp),
            helper(cost, n - 2,dp)
        );
    }
}