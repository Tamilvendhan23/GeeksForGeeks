class Solution {
    public int longCommSubstr(String s1, String s2) {
        int n = s1.length(), m = s2.length();
        if (n == 0 || m == 0) return 0;

        int[] prev = new int[m + 1];
        int[] curr = new int[m + 1];
        int best = 0;

        for (int i = 1; i <= n; i++) {
            char c = s1.charAt(i - 1);
            for (int j = 1; j <= m; j++) {
                if (c == s2.charAt(j - 1)) {
                    curr[j] = prev[j - 1] + 1;
                    if (curr[j] > best) best = curr[j];
                } else {
                    curr[j] = 0;
                }
            }
            int[] tmp = prev;
            prev = curr;
            curr = tmp;
        }
        return best;
    }
}