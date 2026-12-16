class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int start = -1, odd = 0;
        for (int i = 0; i < n; i++) {
            int d = adj.get(i).size();
            if (d % 2 == 1) odd++;
            if (d > 0 && start == -1) start = i;
        }
        if (start == -1) return 2;

        boolean[] vis = new boolean[n];
        int[] queue = new int[n];
        int head = 0, tail = 0;
        queue[tail++] = start;
        vis[start] = true;
        while (head < tail) {
            int u = queue[head++];
            for (int v : adj.get(u)) {
                if (!vis[v]) {
                    vis[v] = true;
                    queue[tail++] = v;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            if (adj.get(i).size() > 0 && !vis[i]) return 0;
        }

        if (odd == 0) return 2;
        if (odd == 2) return 1;
        return 0;
    }
}