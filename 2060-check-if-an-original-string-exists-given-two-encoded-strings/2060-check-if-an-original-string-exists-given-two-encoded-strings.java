class Solution {
    String a, b;
    Boolean[][][] dp;

    public boolean possiblyEquals(String s1, String s2) {
        a = s1;
        b = s2;
        dp = new Boolean[a.length() + 1][b.length() + 1][2000];
        return solve(0, 0, 0);
    }

    // diff = how many chars a is ahead of b
    private boolean solve(int i, int j, int diff) {
        if (i == a.length() && j == b.length()) return diff == 0;
        if (dp[i][j][diff + 1000] != null) return dp[i][j][diff + 1000];

        boolean res = false;
        if (i < a.length() && Character.isDigit(a.charAt(i))) {
            int num = 0;
            for (int k = i; k < a.length() && Character.isDigit(a.charAt(k)); k++) {
                num = num * 10 + (a.charAt(k) - '0');
                if (solve(k + 1, j, diff + num)) {
                    res = true;
                    break;
                }
            }
        } else if (j < b.length() && Character.isDigit(b.charAt(j))) {
            int num = 0;
            for (int k = j; k < b.length() && Character.isDigit(b.charAt(k)); k++) {
                num = num * 10 + (b.charAt(k) - '0');
                if (solve(i, k + 1, diff - num)) {
                    res = true;
                    break;
                }
            }
        } else if (diff > 0) {
            res = j < b.length() && solve(i, j + 1, diff - 1);
        } else if (diff < 0) {
            res = i < a.length() && solve(i + 1, j, diff + 1);
        } else if (i < a.length() && j < b.length() && a.charAt(i) == b.charAt(j)) {
            res = solve(i + 1, j + 1, 0);
        }

        return dp[i][j][diff + 1000] = res;
    }
}