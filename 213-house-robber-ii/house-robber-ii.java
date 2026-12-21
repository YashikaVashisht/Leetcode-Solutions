class Solution {
      public int helper(int[] nums , int i, int[] dp){
        if(i<0) return 0;
        if(i==0) return dp[i]=nums[i];
        if(dp[i]!=-1) return dp[i];
        int pick = nums[i] +helper(nums , i-2, dp);
        int notPick= helper(nums , i-1, dp);
        return dp[i]= Math.max(pick , notPick);
    }

    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];
        int[] nums1= new int[n-1];
        for(int i=1;i<n;i++){
            nums1[i-1]=nums[i];//leave out first element
        }

        int[] nums2= new int[n-1];
        for(int i=0;i<n-1;i++){// leave out last element
            nums2[i]=nums[i];
        }

        int[] dp1= new int[n-1];
        int[] dp2= new int[n-1];
        Arrays.fill(dp1,-1);
        Arrays.fill(dp2,-1);
        return Math.max(helper(nums1,n-2, dp1), helper( nums2, n-2, dp2));
    }
}