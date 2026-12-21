class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        int n = hand.length;
        if(n % groupSize!=0) return false;

        TreeMap<Integer, Integer> tm = new TreeMap<>();
        for(int i=0;i<n;i++){
            tm.put(hand[i], tm.getOrDefault(hand[i],0)+1);
        }

        while(!tm.isEmpty()){
            int curr= tm.firstKey();
            for(int i=0;i<groupSize;i++){
                int num = curr+i;
                if(!tm.containsKey(num)){
                    return false;
                }
                tm.put(num,tm.get(num)-1);
                if (tm.get(num) == 0) {
                    tm.remove(num);
                }
            }
        }
        return true;


    }
}