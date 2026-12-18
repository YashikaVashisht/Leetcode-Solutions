class Solution {
    public int helper(int i, int j , int[] nums1, int[] nums2 ,int[][] dp  ){
        if(i<0 || j<0) return 0;
        if(dp[i][j]!= -1 ) return dp[i][j];
        if(nums1[i]==nums2[j]){
            return dp[i][j]= 1+ helper(i-1,j-1,nums1,nums2, dp);
        }else{
            return dp[i][j]= Math.max(helper(i-1,j,nums1,nums2, dp),
            helper(i,j-1,nums1,nums2, dp));
        }
    }
    public int maxUncrossedLines(int[] nums1, int[] nums2) {
        int n=nums1.length;
        int m = nums2.length;
        int[][] dp = new int[n][m];
        for(int[] it:dp){
            Arrays.fill(it,-1);
        }
        return helper(n-1,m-1,nums1,nums2, dp);
    }
}