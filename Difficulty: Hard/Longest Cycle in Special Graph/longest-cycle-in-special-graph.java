class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] walkId = new int[n];
        int[] step = new int[n];
        Arrays.fill(walkId, -1);
        int best = -1;

        for (int s = 0; s < n; s++) {
            if (walkId[s] != -1) continue;
            int cur = s, cnt = 0;
            while (cur != -1 && walkId[cur] == -1) {
                walkId[cur] = s;
                step[cur] = cnt++;
                if (adj.get(cur).isEmpty()) {
                    cur = -1;
                } else {
                    cur = adj.get(cur).get(0);
                }
            }
            if (cur != -1 && walkId[cur] == s) {
                best = Math.max(best, cnt - step[cur]);
            }
        }
        return best;
    }
}