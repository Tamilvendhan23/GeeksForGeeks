class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        long[] keys = new long[n];
        for (int i = 0; i < n; i++) keys[i] = ((long) arr[i] << 17) | i;
        java.util.Arrays.sort(keys);

        int count = 1;
        boolean inc = false;
        int prev = (int) (keys[0] & ((1 << 17) - 1));
        for (int k = 1; k < n; k++) {
            int cur = (int) (keys[k] & ((1 << 17) - 1));
            if (cur > prev) {
                inc = true;
            } else if (inc) {
                count++;
                inc = false;
            }
            prev = cur;
        }
        return count;
    }
};