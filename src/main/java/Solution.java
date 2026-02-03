class Solution {
    public boolean isTrionic(int[] nums) {
        int c = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                return false;
            }
            if (c == 0) {
                if (nums[i] > nums[i - 1]) {
                    c = 1;
                } else return false;
            } else if (c == 1) {
                if (nums[i] < nums[i - 1]) {
                    c = 2;
                }
            } else if (c == 2) {
                if (nums[i] > nums[i - 1]) {
                    c = 3;
                }
            }
            if (c == 3) {
                if (nums[i] <= nums[i - 1]) {
                    return false;
                }
            }
        }
        return c == 3;
    }
}