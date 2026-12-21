class Solution {
    public int characterReplacement(String s, int k) {
       int[] f= new int[26];
       int i=0;
       int j=0;
       int maxi=0;
       int ans=0;
       while(j<s.length()){
            char ch = s.charAt(j);
            f[ch-'A']++;
            maxi= Math.max(maxi , f[ch-'A']);
            int win= j-i+1;
            if(win - maxi >k){ // count of b 
                f[s.charAt(i) - 'A']--;
                i++;
            }
            ans = Math.max(ans, j-i+1);
            j++;
       }
       return ans;
    }
}