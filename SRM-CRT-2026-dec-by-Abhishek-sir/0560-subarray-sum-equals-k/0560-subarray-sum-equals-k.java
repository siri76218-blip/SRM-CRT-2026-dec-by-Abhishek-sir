class Solution {
    public int subarraySum(int[] nums, int k) {
        int tot_count = 0;

        for(int i = 0; i < nums.length; i++) {
            int sum = 0;

            for(int j = i; j < nums.length; j++) {
                sum += nums[j];

                if(sum == k) {
                    tot_count++;
                }
            }
        }

        return tot_count;
    }
}