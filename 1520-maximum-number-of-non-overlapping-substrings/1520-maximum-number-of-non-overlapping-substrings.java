class Solution {
    int[] first = new int[26];
    int[] last = new int[26];

    public List<String> maxNumOfSubstrings(String s) {
        int n = s.length();
        Arrays.fill(first, -1);
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            if (first[c] == -1) first[c] = i;
            last[c] = i;
        }

        List<String> res = new ArrayList<>();
        int prevEnd = -1;
        for (int i = 0; i < n; i++) {
            if (first[s.charAt(i) - 'a'] != i) continue;

            int end = getEnd(s, i);
            if (end == -1) continue;

            // lies inside the previous one, so take this smaller one instead
            if (i < prevEnd) {
                res.remove(res.size() - 1);
            }
            res.add(s.substring(i, end + 1));
            prevEnd = end;
        }
        return res;
    }

    private int getEnd(String s, int start) {
        int end = last[s.charAt(start) - 'a'];
        for (int j = start; j <= end; j++) {
            int c = s.charAt(j) - 'a';
            if (first[c] < start) return -1;
            end = Math.max(end, last[c]);
        }
        return end;
    }
}