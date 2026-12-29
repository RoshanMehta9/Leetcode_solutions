class Solution {
    public boolean canAliceWin(int[] nums) {
        int n = nums.length;
        int sum = 0;
        int sum2 = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] < 10) {
                sum = sum + nums[i];
            } else {
                sum2 = sum2 + nums[i];
            }
        }
        if (sum > sum2 || sum2 > sum) {
            return true;
        } else {
            return false;
        }
    }
}