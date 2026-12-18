class Solution {
    int n=0,m=0;
    public int helper(int i , int j, String s, String t, int[][] dp){
        if(i>n-1 || j>m-1) return 0;
        if(dp[i][j]!= -1) return dp[i][j];
        if(s.charAt(i)==t.charAt(j)){
            return dp[i][j]= 1+helper(i+1,j+1,s,t,dp);
        }else{
            return dp[i][j]=Math.max(helper(i+1,j,s,t,dp), helper(i,j+1,s,t,dp));
        }

    }
    public int longestCommonSubsequence(String s, String t) {
        n = s.length();
        m = t.length();
        int[][] dp = new int[n][m];
        for(int[] it:dp){
            Arrays.fill(it,-1);
        }
        return helper(0,0, s,t,dp);
    }
}