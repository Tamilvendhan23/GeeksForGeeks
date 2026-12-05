class Solution {
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();
        boolean[] visited = new boolean[v];
        Deque<Integer> finishOrder = new ArrayDeque<>();

        // First DFS: store vertices by finishing time
        for (int i = 0; i < v; i++) {
            if (!visited[i]) {
                dfs(i, adj, visited, finishOrder);
            }
        }

        // Build transpose (reverse all edges)
        ArrayList<ArrayList<Integer>> reversed = new ArrayList<>();
        for (int i = 0; i < v; i++) {
            reversed.add(new ArrayList<>());
        }

        for (int u = 0; u < v; u++) {
            for (int next : adj.get(u)) {
                reversed.get(next).add(u);
            }
        }

        // Second DFS on reversed graph, in reverse finishing order
        Arrays.fill(visited, false);
        int sccCount = 0;

        while (!finishOrder.isEmpty()) {
            int node = finishOrder.pop();

            if (!visited[node]) {
                sccCount++;
                dfs(node, reversed, visited, null);
            }
        }

        return sccCount;
    }

    private void dfs(int node,
                     ArrayList<ArrayList<Integer>> graph,
                     boolean[] visited,
                     Deque<Integer> finishOrder) {

        visited[node] = true;

        for (int next : graph.get(node)) {
            if (!visited[next]) {
                dfs(next, graph, visited, finishOrder);
            }
        }

        if (finishOrder != null) {
            finishOrder.push(node);
        }
    }
}