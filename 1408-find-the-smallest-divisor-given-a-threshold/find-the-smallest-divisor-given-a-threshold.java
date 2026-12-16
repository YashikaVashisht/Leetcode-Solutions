class Solution {
    public int helper(int[] nums , int div){
        int sum=0;
        for(int num:nums){
            if(num<=div){
                sum+=1;
            }else{
                sum+= Math.ceil((double) num/div);
            }
        }
        return sum;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int l= 1;
        int r= 0;
        for(int n: nums){
            r=Math.max(r,n);
        }
        int res=0;
        while(l<=r){
            int mid=(l+r)/2;
            int divisorSUM= helper(nums, mid);
            if(divisorSUM<=threshold){
                res=mid;
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return res;
    }
}