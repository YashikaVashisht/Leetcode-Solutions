class Solution {
    public int helper(int[] weights, int w){ //w is the temp weight possible
        int load=0;
        int day=1;
        for(int weight:weights){
            if(weight+load > w){
                day++;
                load= weight; 
            }else{
                load+=weight;
            }
        }
        return day;
        
    } 
    public int shipWithinDays(int[] weights, int days) {
        int l=0;
        int r=0;
        for(int it: weights){
            r+=it;
            l=Math.max(l,it);
        }
        int res=0;
        // System.out.println(l+""+r);
        while(l<=r){
            int mid= (l+r)/2;
            int d= helper(weights, mid);
            if(d<=days){
                res=mid;
                r= mid-1;
            }else{
                l=mid+1;
            }
        }
        return res;
    }
}