class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        int ans = Integer.MAX_VALUE;

        int[] dist = new int[V];
        int[] parent = new int[V];
        int[] queue = new int[V];

        for (int s = 0; s < V; s++) {
            Arrays.fill(dist, -1);
            int head = 0, tail = 0;
            queue[tail++] = s;
            dist[s] = 0;
            parent[s] = -1;

            while (head < tail) {
                int u = queue[head++];
                // Further levels can't give a shorter cycle than the best so far
                if (2 * dist[u] + 1 >= ans) break;

                for (int v : adj.get(u)) {
                    if (dist[v] == -1) {
                        dist[v] = dist[u] + 1;
                        parent[v] = u;
                        queue[tail++] = v;
                    } else if (v != parent[u]) {
                        ans = Math.min(ans, dist[u] + dist[v] + 1);
                    }
                }
            }
        }
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}