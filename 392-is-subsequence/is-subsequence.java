class Solution {
    public boolean helper( String s, String t, int i, int j){
        // if(i==0 && j==0) return true;
        // if(i<0 || j<0){
        //     return false;
        // }
        if(i<0) return true;
        if(j<0) return false;

        boolean match=false, unmatch=false;
        if(s.charAt(i)==t.charAt(j)){
            match= helper(s,t,i-1,j-1);
        }else{
            unmatch= helper(s,t,i,j-1);
        }
        return match || unmatch;
    }
    public boolean isSubsequence(String s, String t) {
        if(s=="") return true;
        return helper(s,t,s.length()-1, t.length()-1);
    }
}