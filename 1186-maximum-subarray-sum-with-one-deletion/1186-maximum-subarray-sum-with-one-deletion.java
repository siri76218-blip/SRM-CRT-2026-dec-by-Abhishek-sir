class Solution {
    public int maximumSum(int[] nums) {
        int nd = nums[0];
        int oned = 0;
        int max = nums[0];

        for (int i = 1; i < nums.length; i++) {
            oned = Math.max(nd, oned + nums[i]);
            nd = Math.max(nums[i], nd + nums[i]);

            max = Math.max(max, Math.max(oned, nd));
        }

        return max;
    }
}