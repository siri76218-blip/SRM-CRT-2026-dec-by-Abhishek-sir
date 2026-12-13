class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int lo = 0, hi = n - 1;

        // find index of the smallest element (the rotation point)
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] > nums[hi]) lo = mid + 1;
            else hi = mid;
        }
        int pivot = lo;

        // search in the half where target could be
        if (target >= nums[pivot] && target <= nums[n - 1]) {
            return binarySearch(nums, target, pivot, n - 1);
        }
        return binarySearch(nums, target, 0, pivot - 1);
    }

    private int binarySearch(int[] nums, int target, int start, int end) {
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] == target) return mid;
            if (target < nums[mid]) end = mid - 1;
            else start = mid + 1;
        }
        return -1;
    }
        
}
