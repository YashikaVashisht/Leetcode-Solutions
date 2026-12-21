class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double  maxi=Double.NEGATIVE_INFINITY;
        int n= nums.length;
        if(n<k) return -1;
        int i=0;
        int j=0;
        int sum=0;
        while(j<n){
            sum+=nums[j];

            if(j-i+1>k){
                sum-=nums[i];
                i++;
            }

            if(j-i+1==k){
                maxi=Math.max(maxi , sum);
            }
                
            
            j++;
        }
        return maxi/k;
        
    }
}