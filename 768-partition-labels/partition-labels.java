class Solution {
    public List<Integer> partitionLabels(String s) {
        int n = s.length();
        List<Integer> res= new ArrayList<>();
        HashMap<Character, Integer> hm = new HashMap<>();
        for(int i=n-1;i>=0;i--){
            char ch = s.charAt(i);
            if(!hm.containsKey(ch)){
                hm.put(ch,i);
            }
        }

        int i=0;
        while(i<n){
            int end = hm.get(s.charAt(i));
            int j=i;
            while(j<end){
                end= Math.max(end, hm.get(s.charAt(j)));
                j++;
            }
            res.add(j-i+1);
            i=end+1;
        }
        return res;
    }
}