class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        hm.put(0,1);
        int sum=0;
        int count=0;
        for(int num:nums){
            sum+=num;
            int rem = ((sum % k) + k)%k;
            if(hm.containsKey(rem)){
                count+=hm.get(rem);
            }
            hm.put(rem, hm.getOrDefault(rem,0)+1);
        }
        return count;
    }
}