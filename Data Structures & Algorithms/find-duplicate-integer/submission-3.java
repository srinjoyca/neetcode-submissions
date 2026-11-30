class Solution {
    public int findDuplicate(int[] nums) {
        //the idea is to use a hashmap easy or a hashset, if something violates boom, but O(1) space suggests that hashmap/set isn't the answer
        HashSet<Integer> hs = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (hs.contains(nums[i])) return nums[i];
            hs.add(nums[i]);
        }
        return 0;
    }
}
