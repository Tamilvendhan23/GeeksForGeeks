class Solution {
    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] first = bfs(0, adj, n);
        int[] second = bfs(first[0], adj, n);
        return second[1];
    }

    // returns {farthest vertex, its distance}
    private int[] bfs(int src, ArrayList<ArrayList<Integer>> adj, int n) {
        int[] dist = new int[n];
        Arrays.fill(dist, -1);
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.add(src);
        dist[src] = 0;
        int far = src;
        while (!q.isEmpty()) {
            int u = q.poll();
            if (dist[u] > dist[far]) far = u;
            for (int v : adj.get(u)) {
                if (dist[v] == -1) {
                    dist[v] = dist[u] + 1;
                    q.add(v);
                }
            }
        }
        return new int[]{far, dist[far]};
    }
}