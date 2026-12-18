class Solution {
    public int helper(int[] coins, int amt, int i,int[][] dp ){
        if(amt == 0) return 0;
        if(amt < 0) return (int)1e9;
        if(i==0){
            if(amt%coins[0]==0){
                return amt/coins[0];
            }
            return (int)1e9;
        }
        if(dp[i][amt] != -1) return dp[i][amt];
    
        int pick=(int)1e9;;
        int notpick= helper(coins, amt, i-1, dp);
        if(coins[i] <= amt){
            pick= 1+helper(coins, amt-coins[i], i, dp);
        }
        return dp[i][amt] = Math.min(pick , notpick);
    }
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n][amount + 1];
        for(int[] row : dp) {
            Arrays.fill(row, -1);
        }
        int ans= helper(coins, amount, n-1,dp);
        return ans >= (int)1e9 ? -1 : ans;
    }
}  