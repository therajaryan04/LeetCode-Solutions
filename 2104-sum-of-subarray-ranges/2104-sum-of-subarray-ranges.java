import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        long sumMax = sumSubarrayExtremes(nums, true);
        long sumMin = sumSubarrayExtremes(nums, false);
        return sumMax - sumMin;
    }

    private long sumSubarrayExtremes(int[] nums, boolean isMax) {
        int n = nums.length;
        Deque<Integer> stack = new ArrayDeque<>();
        long total = 0;

        for (int i = 0; i <= n; i++) {
            int currVal = (i == n)
                ? (isMax ? Integer.MAX_VALUE : Integer.MIN_VALUE)
                : nums[i];

            while (!stack.isEmpty() && shouldPop(nums[stack.peek()], currVal, isMax)) {
                int mid = stack.pop();
                int leftBoundary = stack.isEmpty() ? -1 : stack.peek();
                int rightBoundary = i;

                long leftCount = mid - leftBoundary;
                long rightCount = rightBoundary - mid;
                total += (long) nums[mid] * leftCount * rightCount;
            }

            stack.push(i);
        }

        return total;
    }

    private boolean shouldPop(int stackVal, int currVal, boolean isMax) {
        return isMax ? (stackVal <= currVal) : (stackVal >= currVal);
    }
}