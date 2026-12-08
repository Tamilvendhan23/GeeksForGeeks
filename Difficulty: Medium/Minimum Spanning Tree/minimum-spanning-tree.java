class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);

        // {edgeWeight, vertex}
        pq.offer(new int[]{0, 0});
        int totalWeight = 0;

        while (!pq.isEmpty()) {
            int[] top = pq.poll();
            int weight = top[0];
            int u = top[1];

            if (visited[u]) continue;

            visited[u] = true;
            totalWeight += weight;

            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int w = edge.get(1);

                if (!visited[v]) {
                    pq.offer(new int[]{w, v});
                }
            }
        }

        return totalWeight;
    }
}