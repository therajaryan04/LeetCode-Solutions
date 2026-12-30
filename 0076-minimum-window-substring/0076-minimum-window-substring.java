class Solution {
    public String minWindow(String s, String t) {
        int[] need = new int[128];
        for (char c : t.toCharArray()) {
            need[c]++;
        }

        int left = 0, count = t.length();
        int start = 0, minLen = Integer.MAX_VALUE;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (need[c] > 0) count--;
            need[c]--;

            // window has everything, try to shrink it
            while (count == 0) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }
                char d = s.charAt(left);
                need[d]++;
                if (need[d] > 0) count++;
                left++;
            }
        }

        if (minLen == Integer.MAX_VALUE) return "";
        return s.substring(start, start + minLen);
    }
}