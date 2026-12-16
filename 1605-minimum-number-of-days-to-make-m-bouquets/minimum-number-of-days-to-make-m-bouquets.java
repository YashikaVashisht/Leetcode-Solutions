class Solution {
    public boolean helper(int[] bloomDay, int m, int k, int day){
        int count=0;
        for(int i=0;i<bloomDay.length;i++){
            if(bloomDay[i] <= day){
                count++;
                if(count==k){//one boquet made
                    m--;
                    count=0;//reseting
                    if(m==0) return true;
                }
            }else{
                count=0;
            }
        }
        return false;
    }
    public int minDays(int[] bloomDay, int m, int k) {
        int n = bloomDay.length;

        if(m*k > n) return -1; 
        // even all flowers  are bloom, the count of flower is less then req
        int mini=Integer.MAX_VALUE;
        int maxi=-1;
        for(int i: bloomDay){
            maxi= Math.max(maxi,i);
           mini= Math.min(mini, i);
        }

        int l= mini;
        int r= maxi;
        int ans=-1;
        while(l<=r){
            int mid= (l+r)/2;
            if(helper(bloomDay,m,k,mid)){
                ans= mid;
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return ans;
    }
}