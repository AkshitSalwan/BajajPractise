class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        if (n == 0 || k == 0) {
            return;
        }
        int er = k % n;
        reverse(nums, 0, n - 1);
        reverse(nums, 0, er - 1);
        reverse(nums, er, n - 1);
    }

    private void reverse(int[] arr, int left, int right) {
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}
