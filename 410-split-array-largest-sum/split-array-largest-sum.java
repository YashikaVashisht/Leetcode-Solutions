class Solution {
    public int countSubarrays(int[] nums, int limit) {
        int subarrays = 1;
        int currentSum = 0;
        for (int i = 0; i < nums.length; i++) {
            if (currentSum + nums[i] <= limit) {
                currentSum += nums[i];
            } else {
                subarrays++;
                currentSum = nums[i];
            }
        }
        return subarrays;
    }

    public int splitArray(int[] nums, int k) {
        int n = nums.length;
        int sum = 0;
        int maxElement = 0;

        for (int num : nums) {
            maxElement = Math.max(maxElement, num);
            sum += num;
        }

        int low = maxElement;
        int high = sum;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int required = countSubarrays(nums, mid);
            if (required <= k) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }
}