class Solution {
    public ArrayList<Integer> shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                           int src, int dest) {
        int V = adj.size();
        long INF = Long.MAX_VALUE / 4;
        long[] dist = new long[V + 1];
        Arrays.fill(dist, INF);
        dist[dest] = 0;

        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        pq.add(new long[]{0, dest});

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            int u = (int) cur[1];
            if (cur[0] > dist[u]) continue;
            for (ArrayList<Integer> e : adj.get(u - 1)) {
                int v = e.get(0), w = e.get(1);
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.add(new long[]{dist[v], v});
                }
            }
        }

        ArrayList<Integer> res = new ArrayList<>();
        if (dist[src] >= INF) {
            res.add(-1);
            return res;
        }

        int u = src;
        res.add(u);
        while (u != dest) {
            int best = Integer.MAX_VALUE;
            for (ArrayList<Integer> e : adj.get(u - 1)) {
                int v = e.get(0), w = e.get(1);
                if (dist[v] < INF && dist[v] + w == dist[u] && v < best) {
                    best = v;
                }
            }
            u = best;
            res.add(u);
        }
        return res;
    }
}