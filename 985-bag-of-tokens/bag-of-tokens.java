class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        int n = tokens.length;
        Arrays.sort(tokens);
        int score=0;
        int i=0;
        int j = n-1;
        int maxi=0;
        while(i<=j){
            if(tokens[i] <= power){
                power-=tokens[i];
                score++;
                i++;
                maxi=Math.max(maxi,score);
            }else if(score>0){
                    score--;
                    power+=tokens[j];
                    j--;
            }else{
                break;
            }
            
        }
        return maxi;
    }
}