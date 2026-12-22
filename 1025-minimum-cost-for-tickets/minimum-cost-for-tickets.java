class Solution {
    int n =0;
    public int helper(int[] days, int[] costs, int i, int[] dp){
        if(i>=n) return 0;
        if (dp[i] != -1) return dp[i];
        int one=costs[0]+ helper(days, costs, i+1,dp);
        int j =i;
        while(j<n && days[j] < days[i]+7){
            j++;
        }
        int seven= costs[1]+helper(days, costs, j,dp);
    
        j=i;
        while(j<n && days[j] < days[i]+30){
            j++;
        }
        int thirty= costs[2]+helper(days, costs, j,dp);
        return dp[i]= Math.min(thirty, Math.min(seven, one));
    }
    public int mincostTickets(int[] days, int[] costs) {
        n = days.length;
         int[] dp = new int[n];
        Arrays.fill(dp, -1);
        return helper(days , costs, 0,dp);
    }
}