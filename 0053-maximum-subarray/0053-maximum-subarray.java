class Solution {
    public int maxSubArray(int[] nums) {
        int sum = 0;
        int max = nums[0];

        for (int x : nums) {
            sum += x;
            max = Math.max(max, sum);
            // negative sum will only pull down the next part
            if (sum < 0) sum = 0;
        }
        return max;
    }
}