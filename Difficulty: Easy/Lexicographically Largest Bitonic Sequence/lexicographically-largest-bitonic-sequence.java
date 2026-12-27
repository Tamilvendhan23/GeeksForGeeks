class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        long maxLen = 2L * (r - l) + 1;
        if (n > maxLen) return new int[]{-1};

        int d = Math.min(n - 2, r - l);   // elements after the peak
        int k = n - 1 - d;                // elements before the peak

        int[] res = new int[n];
        int idx = 0;
        for (int i = k; i >= 1; i--) res[idx++] = r - i;
        res[idx++] = r;
        for (int i = 1; i <= d; i++) res[idx++] = r - i;
        return res;
    }
}