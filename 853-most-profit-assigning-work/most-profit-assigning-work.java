class Solution {
    public int maxProfitAssignment(int[] difficulty, int[] profit, int[] worker) {
        int n = difficulty.length;
        int[][] job= new int[n][2];
        for(int i=0;i<n;i++){
            job[i][0]=difficulty[i];
            job[i][1]=profit[i];
        }
        Arrays.sort(job, (a, b) -> Integer.compare(a[0],b[0]));
        //sort based on difficlult ascending 

        Arrays.sort(worker);

        int i=0;// track the best profitable job
        int maxi=0;
        int res=0;
        for(int w=0;w<worker.length;w++){
            //find the best job wth more profit
            while(i<n && job[i][0]<=worker[w]){
                maxi=Math.max(maxi , job[i][1]);
                i++;
            }
            // System.out.println(res);
            res+=maxi;
        }
        return res;

    }
}