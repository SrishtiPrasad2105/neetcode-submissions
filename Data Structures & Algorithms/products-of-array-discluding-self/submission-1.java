class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prod = 1;
        int zeros = 0;
        for (int n : nums) {
            if (n == 0) zeros++;
            else prod *= n;          // product of non-zero numbers only
        }
 int[] ans = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            if (zeros > 1) {
                ans[i] = 0;                       // 2+ zeros: everything is 0
            } else if (zeros == 1) {
                ans[i] = (nums[i] == 0) ? prod : 0; // only the zero's slot is non-zero
            } else {
                ans[i] = prod / nums[i];          // no zeros: normal division
            }
        }
        return ans;
    }
}  
