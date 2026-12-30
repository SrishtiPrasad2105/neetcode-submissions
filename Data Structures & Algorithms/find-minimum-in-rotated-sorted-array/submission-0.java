class Solution {
    public int findMin(int[] nums) {
         int left = 0, right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] > nums[right]) {
                left = mid + 1;   // minimum is right of mid
            } else {
                right = mid;      // minimum is mid or left of it
            }
        }

        return nums[left];
    }
}
