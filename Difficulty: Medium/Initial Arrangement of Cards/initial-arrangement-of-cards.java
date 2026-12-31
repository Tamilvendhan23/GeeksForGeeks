class Solution {
    int[] bit;
    int N, LOG;

    void update(int i, int v) {
        for (i++; i <= N; i += i & -i) bit[i] += v;
    }

    // returns 0-based original position of the j-th (1-based) remaining element
    int kth(int j) {
        int pos = 0;
        for (int p = LOG; p > 0; p >>= 1) {
            if (pos + p <= N && bit[pos + p] < j) {
                pos += p;
                j -= bit[pos];
            }
        }
        return pos; // 0-based index
    }

    public ArrayList<Integer> rotation(int n) {
        N = n;
        bit = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            bit[i] += 1;
            int j = i + (i & -i);
            if (j <= n) bit[j] += bit[i];
        }
        LOG = Integer.highestOneBit(n);

        int[] res = new int[n];
        int m = n, s = 0;
        for (int k = 1; k <= n; k++) {
            int idx = (int) (((long) s + k) % m);
            int pos = kth(idx + 1);
            res[pos] = k;
            update(pos, -1);
            m--;
            s = m > 0 ? idx % m : 0;
        }

        ArrayList<Integer> ans = new ArrayList<>(n);
        for (int x : res) ans.add(x);
        return ans;
    }
}