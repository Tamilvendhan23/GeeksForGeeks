class Solution {
    public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        int[] dist = new int[n];
        java.util.Arrays.fill(dist, -1);

        java.util.Queue<Integer> queue = new java.util.LinkedList<>();
        queue.add(u);
        visited[u] = true;
        dist[u] = 0;

        while (!queue.isEmpty()) {
            int node = queue.poll();
            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    dist[neighbor] = dist[node] + 1;
                    if (neighbor == v) {
                        return dist[neighbor];
                    }
                    queue.add(neighbor);
                }
            }
        }
        return -1; // v is not reachable from u
    }
}