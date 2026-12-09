import java.util.*;

class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size();
        List<int[]> edges = new ArrayList<>();
        // edge list with ids; add each undirected edge once
        List<List<int[]>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        for (int u = 0; u < n; u++) {
            for (ArrayList<Integer> p : adj.get(u)) {
                int v = p.get(0), w = p.get(1);
                if (u < v) {
                    int id = edges.size();
                    edges.add(new int[]{u, v, w});
                    g.get(u).add(new int[]{v, w, id});
                    g.get(v).add(new int[]{u, w, id});
                } else if (u == v) {
                    continue; // self-loop ignored
                }
            }
        }
        // Handle edges listed only from the larger endpoint (asymmetric input)
        // Input is symmetric by problem definition, so the u<v pass is enough.

        int INF = Integer.MAX_VALUE / 2;
        int best = INF;
        for (int[] e : edges) {
            int src = e[0], dst = e[1], w = e[2];
            int skip = edges.indexOf(e);
            int[] dist = new int[n];
            Arrays.fill(dist, INF);
            dist[src] = 0;
            PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
            pq.add(new int[]{0, src});
            while (!pq.isEmpty()) {
                int[] cur = pq.poll();
                int d = cur[0], u = cur[1];
                if (d > dist[u]) continue;
                if (d + w >= best) break; // pruning
                if (u == dst) break;
                for (int[] nx : g.get(u)) {
                    if (nx[2] == skip) continue;
                    int nd = d + nx[1];
                    if (nd < dist[nx[0]]) {
                        dist[nx[0]] = nd;
                        pq.add(new int[]{nd, nx[0]});
                    }
                }
            }
            if (dist[dst] < INF) best = Math.min(best, dist[dst] + w);
        }
        return best;
    }
}