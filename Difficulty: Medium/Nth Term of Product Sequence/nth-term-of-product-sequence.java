class Solution {
    static final long MOD = 1_000_000_007L;

    long power(long b, long e) {
        long r = 1;
        b %= MOD;
        while (e > 0) {
            if ((e & 1) == 1) r = r * b % MOD;
            b = b * b % MOD;
            e >>= 1;
        }
        return r;
    }

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;
        if (n < k) return arr[n];

        long[] f = new long[n + 1];
        long P = 1;                       // product of the last k terms
        for (int i = 0; i < k; i++) {
            f[i] = arr[i] % MOD;
            P = P * f[i] % MOD;
        }

        for (int i = k; i <= n; i++) {
            f[i] = P;                     // F(i) = product of previous k terms
            // slide window: add F(i), remove F(i-k)
            P = P * f[i] % MOD * power(f[i - k], MOD - 2) % MOD;
        }
        return (int) f[n];
    }
}