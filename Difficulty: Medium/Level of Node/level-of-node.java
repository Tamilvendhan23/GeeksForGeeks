class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        int n = adj.size();
        if (x == 0) return 0;
        int[] dist = new int[n];
        Arrays.fill(dist, -1);
        ArrayDeque<Integer> q = new ArrayDeque<>();
        dist[0] = 0;
        q.add(0);
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v : adj.get(u)) {
                if (dist[v] == -1) {
                    dist[v] = dist[u] + 1;
                    if (v == x) return dist[v];
                    q.add(v);
                }
            }
        }
        return -1;
    }
}