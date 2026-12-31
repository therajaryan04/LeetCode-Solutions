class Solution {
    public int findCenter(int[][] edges) {
        int a = edges[0][0];
        int b = edges[0][1];

        // center is present in every edge, so it must be the common one
        if (a == edges[1][0] || a == edges[1][1]) return a;
        return b;
    }
}