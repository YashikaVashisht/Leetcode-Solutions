class Solution {
    public int minDeletions(String s) {
        int n = s.length();
        HashMap<Character, Integer> hm = new HashMap<>();
        for(char ch : s.toCharArray()){
            hm.put(ch, hm.getOrDefault(ch,0)+1);
        }
        PriorityQueue<Integer> pq= new PriorityQueue<>(Collections.reverseOrder());
        for(int f: hm.values()){
            pq.offer(f);
        }
        int prev= Integer.MAX_VALUE;;
        int del=0;
        while(!pq.isEmpty()){
            int curr = pq.poll();
            if(curr==0) continue;
            if(curr >= prev){
                int new_f=Math.max(0, prev - 1);
                del+= curr-new_f;
                curr= new_f; 
            }
            prev= curr;
        }
        return del;
    }
}