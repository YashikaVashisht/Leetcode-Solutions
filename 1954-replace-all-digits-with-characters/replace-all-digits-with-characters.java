class Solution {
    public char shift(char ch, int x){
        return (char)(ch + x);
    }
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<n;i+=2){
            char ch = s.charAt(i);
            sb.append(ch);
            if(i+1<n){
                int x = s.charAt(i + 1) - '0';
                char nc= shift(ch,x);      
                sb.append(nc);
            }
            
        }
        return sb.toString();
    }
}