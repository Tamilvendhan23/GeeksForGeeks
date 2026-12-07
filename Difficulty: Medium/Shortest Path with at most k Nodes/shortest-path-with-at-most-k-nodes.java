class Solution {
    public int findCheapestCost(int V, int[][] edges, int src, int dst, int k) {
        final int INF = Integer.MAX_VALUE;
        int[] dist = new int[V];
        Arrays.fill(dist, INF);
        dist[src] = 0;

        // At most k intermediate nodes => at most k + 1 edges
        for (int i = 0; i <= k; i++) {
            int[] next = dist.clone();

            for (int[] edge : edges) {
                int u = edge[0];
                int v = edge[1];
                int w = edge[2];

                if (dist[u] != INF && dist[u] + w < next[v]) {
                    next[v] = dist[u] + w;
                }
            }

            dist = next;
        }

        return dist[dst] == INF ? -1 : dist[dst];
    }
}