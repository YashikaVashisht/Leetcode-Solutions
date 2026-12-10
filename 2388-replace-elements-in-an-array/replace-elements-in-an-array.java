class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> hm = new HashMap<>();
        for(int i=0; i<nums.length;i++){
            hm.put(nums[i], i);
        }

        for(int i=0;i<operations.length;i++){
            int old =operations[i][0];
            int newVal =operations[i][1];

            int idx=hm.get(old);
            nums[idx]=newVal;
            hm.remove(old);
            hm.put(newVal, idx);
        }

        return nums;
    }
}