class Solution {
    public int helper(int[] nums , int i, int[] dp ){
        if(i<0) return 0;
        if(i==0) return nums[i];
        if (dp[i] != -1) return dp[i];
        int take= nums[i]+helper(nums , i-2,dp);
        int not= helper(nums , i-1,dp);
        return dp[i] = Math.max(take , not);
    }
    public int deleteAndEarn(int[] nums) {
        int n = nums.length;
        int max = 0;
        for (int num : nums) {
            max = Math.max(max, num);
        }

        int[] points = new int[max + 1];

        for (int num : nums) {
            points[num] += num;
        }
        int[] dp = new int[max + 1];
        Arrays.fill(dp, -1);

        return helper(points, max,dp);
    }
}