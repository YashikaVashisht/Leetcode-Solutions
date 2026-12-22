class Solution {
    int n=0;
    int[][] dp;
    public int helper(int[] nums, int i , int prev){
        if(i==n) return 0;
        if(dp[i][prev+1]!= -1) return dp[i][prev+1];
        int not= helper(nums, i+1, prev);
        int pick=0;
        if(prev== -1 || nums[i] > nums[prev]){
            pick= 1+ helper(nums ,  i+1, i);
        }
        return dp[i][prev+ 1] =Math.max(not , pick);
    }
    public int lengthOfLIS(int[] nums) {
        n = nums.length;
        dp= new int[n][n+1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return helper(nums , 0, -1);
    }
}