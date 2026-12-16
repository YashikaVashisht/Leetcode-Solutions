class Solution {
    public int helper(int[] piles,  int k){
        int hour=0;
        for(int pile:piles){
            if(pile<=k) hour+=1;
            else hour+=Math.ceil((double)pile/k);
        }
        return hour;
        
    }
    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;
        int maxi=0;
        int res=0;
        for(int i:piles){
            maxi=Math.max(maxi, i);
        }
        int l =1;
        int r= maxi;
        while(l<=r){
            int mid = (l+r)/2;
            int k= helper(piles, mid);
            if(k<=h){
                res=mid;
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return res;
    }
}