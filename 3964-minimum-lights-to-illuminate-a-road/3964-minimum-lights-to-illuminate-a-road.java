class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);
                diff[l]++;
                diff[r + 1]--;
            }
        }

        for (int i = 1; i < n; i++) {
            diff[i] += diff[i - 1];
        }

        int ans = 0;
        int i = 0;
        while (i < n) {
            if (diff[i] == 0) {
                ans++;
                i += 3; // bulb at i+1 covers i, i+1, i+2
            } else {
                i++;
            }
        }
        return ans;
    }
}