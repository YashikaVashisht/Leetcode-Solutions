class Solution {
    int n =0;
    public boolean helper(int[] stones , int i , int lastjump, HashMap<Integer, Integer> hm, int[][] dp ){
        if(i==n-1) return true;
        if (dp[i][lastjump] != -1) {
            return dp[i][lastjump] == 1;
        }
        
        //k-1,k,k+1
        for(int j=lastjump-1;j<=lastjump+1;j++){
            if(j<=0) continue;

            int next_stone=stones[i]+j;
            if(hm.containsKey(next_stone)){
                int next_i = hm.get(next_stone);
                if(helper(stones , next_i, j , hm,dp)){
                    dp[i][lastjump] = 1;
                    return true;
                }
            }
        }
        dp[i][lastjump] = 0;
        return false;
    }
    public boolean canCross(int[] stones) {
        n = stones.length;
        HashMap<Integer, Integer> hm = new HashMap<>();
        for(int i=0;i<n;i++){
            hm.put(stones[i],i);
        }

        int[][] dp = new int[n][n];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return helper(stones, 0, 0, hm, dp );
    }
}