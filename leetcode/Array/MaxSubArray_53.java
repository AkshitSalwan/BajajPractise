class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        int maxCurrent = nums[0];
        int maxGlobal = nums[0];

        for (int i = 1; i < n; i++) {
            maxCurrent = Math.max(nums[i], maxCurrent + nums[i]);
              maxGlobal = Math.max(maxGlobal, maxCurrent);
        }

        return maxGlobal;
    }
}
