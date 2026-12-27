class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }
        int n = nums1.length;
        int m = nums2.length;
        int half = (n + m + 1) / 2;
        int low = 0, high = n;
        while (low <= high) {
            int i = (low + high) / 2;
            int j = half - i;
            int l1 = i == 0 ? Integer.MIN_VALUE : nums1[i - 1];
            int r1 = i == n ? Integer.MAX_VALUE : nums1[i];
            int l2 = j == 0 ? Integer.MIN_VALUE : nums2[j - 1];
            int r2 = j == m ? Integer.MAX_VALUE : nums2[j];
            if (l1 > r2) {
                high = i - 1;
            } else if (l2 > r1) {
                low = i + 1;
            } else {
                int left = Math.max(l1, l2);
                if ((n + m) % 2 == 1) {
                    return left;
                }
                return (left + Math.min(r1, r2)) / 2.0;
            }
        }
        return 0;
    }
}