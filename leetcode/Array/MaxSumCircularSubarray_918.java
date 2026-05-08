class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int totalSum = 0;
        int maxKadane = Integer.MIN_VALUE;
        int minKadane = Integer.MAX_VALUE;
        int maxCurrent = 0;
        int minCurrent = 0;

        for (int num : nums) {
            totalSum += num;

            maxCurrent = Math.max(num, maxCurrent + num);
            maxKadane = Math.max(maxKadane, maxCurrent);

            minCurrent = Math.min(num, minCurrent + num);
            minKadane = Math.min(minKadane, minCurrent);
        }

        if (maxKadane < 0) {
            return maxKadane;
        }

        return Math.max(maxKadane, totalSum - minKadane);
    }
}
