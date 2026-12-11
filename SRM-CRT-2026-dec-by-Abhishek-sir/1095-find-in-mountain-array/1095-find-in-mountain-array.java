/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */
class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int n = mountainArr.length();
        int peak = findPeak(mountainArr, n);

        // search ascending part first (need the smallest index)
        int ans = binarySearch(mountainArr, target, 0, peak, true);
        if (ans != -1) return ans;

        // then descending part
        return binarySearch(mountainArr, target, peak + 1, n - 1, false);
    }

    private int findPeak(MountainArray arr, int n) {
        int start = 0, end = n - 1;
        while (start < end) {
            int mid = start + (end - start) / 2;
            if (arr.get(mid) > arr.get(mid + 1)) {
                end = mid;
            } else {
                start = mid + 1;
            }
        }
        return start;
    }

    private int binarySearch(MountainArray arr, int target, int start, int end, boolean isAsc) {
        while (start <= end) {
            int mid = start + (end - start) / 2;
            int val = arr.get(mid);
            if (val == target) return mid;

            if (isAsc) {
                if (target < val) end = mid - 1;
                else start = mid + 1;
            } else {
                if (target > val) end = mid - 1;
                else start = mid + 1;
            }
        }
        return -1;
    }
}