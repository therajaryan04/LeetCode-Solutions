class Solution {
    public int maxArea(int[] height) {
        int l = 0, r = height.length - 1;
        int max = 0;

        while (l < r) {
            int area = Math.min(height[l], height[r]) * (r - l);
            max = Math.max(max, area);

            // move the shorter line, it is the one limiting the area
            if (height[l] < height[r]) l++;
            else r--;
        }
        return max;
    }
}