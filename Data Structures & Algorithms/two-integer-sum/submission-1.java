class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> seen = new HashMap<>();
        
        for(int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if(seen.containsKey(complement)) {
                int[] answer = new int[]{seen.get(complement), i};
                return answer;
            }
            seen.put(nums[i], i);
        }

        return null;
    }
}
