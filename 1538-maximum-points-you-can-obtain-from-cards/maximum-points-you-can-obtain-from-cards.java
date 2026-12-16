class Solution {
    //appraoch is find the conecutive (n-k) size sum and subtract it from the total 
    public int maxScore(int[] cardPoints, int k) {
        int n= cardPoints.length;
        int win= n-k;

        int total=0;
        for(int card: cardPoints){
            total+=card;
        }
        if (win == 0) return total;

        int sum = 0;
        // First window
        for (int i = 0; i < win; i++){
            sum += cardPoints[i];
        }

        int minSum = sum;
        // Sliding window
        for (int i = win; i < n; i++){
            sum += cardPoints[i];
            sum -= cardPoints[i - win];

            minSum = Math.min(minSum, sum);
        }

        return total - minSum;
    }
}