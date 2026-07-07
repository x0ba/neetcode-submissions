class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for(Integer num : nums) {
            set.add(num);
        }

        int longest = 0;
        
        for(int num : nums) {
            if(!set.contains(num - 1)) {
                int count = 0;
                int curr = num;
                boolean countActive = true;
                while(countActive) {
                    if(!set.contains(curr + 1)) {
                        longest = Math.max(count, longest);
                        countActive = false;
                    }
                    count++;
                    curr = curr + 1;
                    longest = Math.max(count, longest);
                }
            }
        }
        return longest;
    }
}
