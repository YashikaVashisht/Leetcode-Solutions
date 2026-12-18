class Solution {
    // public boolean helper(int[] nums , int i, int tar, int n){
    //     if(tar==0) return true;
    //     if(i>n-1 || tar<0) return false;
    //     boolean pick = false;
    //     if(tar>= nums[i]) pick = helper(nums,i+1, tar-nums[i],n);
    //     boolean NOTpick = helper(nums,i+1, tar,n);
    //     return pick|| NOTpick;
    // }

    public boolean helper(int[] nums , int i, int tar, int n, Boolean[][] dp){
       if(tar==0) return true;
       if(i==0 ) return nums[0]==tar;

       if(i<0 || tar<0) return false;
        if(dp[i][tar] != null) return dp[i][tar];
        boolean pick = false;
        if(tar>= nums[i]) pick = helper(nums,i-1, tar-nums[i],n, dp);
        boolean NOTpick = helper(nums,i-1, tar,n, dp);
        return dp[i][tar]= pick|| NOTpick;
    }
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum=0;
        for(int it: nums){
            sum+=it;
        }
        if(sum%2!= 0) return false;
        // return helper(nums , 0, sum/2,n);
        Boolean[][] dp = new Boolean[n][(sum/2)+1];
        return helper(nums , n-1, sum/2,n, dp);
    }
}