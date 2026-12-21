class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int n=gas.length;
        int earn= 0;
        int expendtire=0;
        for(int i=0;i<n;i++){
            earn+=gas[i];
            expendtire+=cost[i];
        }

        if(expendtire > earn) return -1;
    
         int total=0;
         int res=0;
        for(int i=0;i<n;i++){
            total+=gas[i]- cost[i];
            if(total < 0) {
                total=0;
                res=i+1;
            }
        }
        return res;
    }
}