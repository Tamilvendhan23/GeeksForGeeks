class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int[] diff = new int[n + 1];

        for (int[] iv : intervals) {
            diff[iv[0]] += iv[2];
            diff[iv[1] + 1] -= iv[2];
        }

        int[] res = new int[n];
        int run = 0;
        for (int i = 0; i < n; i++) {
            run += diff[i];
            res[i] = run;
        }
        return res;
    }
}