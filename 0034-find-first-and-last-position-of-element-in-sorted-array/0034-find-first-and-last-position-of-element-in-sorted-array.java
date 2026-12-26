class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = findIndex(nums, target, true);

        // target is not there, no need to search again
        if (first == -1) {
            return new int[]{-1, -1};
        }

        int last = findIndex(nums, target, false);
        return new int[]{first, last};
    }

    private int findIndex(int[] nums, int target, boolean findFirst) {
        int low = 0;
        int high = nums.length - 1;
        int index = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] < target) {
                low = mid + 1;
            } else if (nums[mid] > target) {
                high = mid - 1;
            } else {
                // found one, save it and keep looking on the side we need
                index = mid;
                if (findFirst) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }
        }

        return index;
    }
}