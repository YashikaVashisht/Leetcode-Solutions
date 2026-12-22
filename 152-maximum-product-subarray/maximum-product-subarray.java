class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int max=Integer.MIN_VALUE;
        for(int l= 0;l<n;l++){
            int r= l;
            int prefix=1;
            while(r<n){
                prefix*=nums[r];
                max= Math.max(max, prefix);
                r++;
            }
        }
        return max;
    }
}