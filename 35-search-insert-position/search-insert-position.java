class Solution {
    public int searchInsert(int[] arr, int tar) {
        int n = arr.length;
        int lo = 0;
        int hi = n - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (arr[mid] == tar)
                return mid;
            else if (arr[mid] > tar)
                hi = mid - 1;
            else
                lo = mid + 1;
        }
        return lo;
    }
}