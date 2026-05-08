class Solution {
    public int fixedSlidingWindow(int[] arr, int k) {
        int n = arr.length;
          int maxSum = 0;
        int windowSum = 0;

        // Calculate sum of first window
        for (int i = 0; i < k; i++) {
              windowSum += arr[i];
        }

        maxSum = windowSum;

        // Slide the window
        for (int i = k; i < n; i++) {
            windowSum = windowSum - arr[i - k] + arr[i];
              maxSum = Math.max(maxSum, windowSum);
        }

        return maxSum;
    }
}
