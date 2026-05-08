class Solution {
    public int slidingWindowTwoPointers(int[] arr, int target) {
        int n = arr.length;
        int left = 0;
        int count = 0;

        for (int right = 0; right < n; right++) {
            while (left <= right && arr[right] - arr[left] > target) {
                left++;
            }
            count += right - left + 1;
        }

        return count;
    }
}
