class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        int diff = n - k;
        int[] nums1 = new int[diff];
        int[] nums2 = new int[n - diff];
        int[] res = new int[n];

        for (int i = 0; i < diff; i++) {
            nums1[i] = nums[i];
        }
        for (int i = diff; i < n; i++) {
            nums2[i - diff] = nums[i];
        }

        for (int i = 0; i < n - diff; i++) {
            res[i] = nums2[i];
        }
        for (int i = 0; i < diff; i++) {
            res[n - diff + i] = nums1[i];
        }
        for (int i = 0; i < n; i++) {
            nums[i] = res[i];
        }

    }
}