class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) return 0;

        Arrays.sort(nums);
        int count = 1, max = 1;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1] + 1) {
                count++;                       // chain vadhli
            } else if (nums[i] != nums[i - 1]) {
                count = 1;                     // chain tutli
            }                                  // duplicate asel tar kahi nahi
            max = Math.max(max, count);
        }
        return max;
    }
}