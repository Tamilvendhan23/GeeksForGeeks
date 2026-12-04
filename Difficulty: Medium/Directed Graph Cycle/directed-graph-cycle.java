class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();
        boolean[] visited = new boolean[v];
        boolean[] recStack = new boolean[v];

        for (int i = 0; i < v; i++) {
            if (!visited[i] && dfs(i, adj, visited, recStack)) {
                return true;
            }
        }
        return false;
    }

    private boolean dfs(int u, ArrayList<ArrayList<Integer>> adj,
                        boolean[] visited, boolean[] recStack) {
        visited[u] = true;
        recStack[u] = true;

        for (int nbr : adj.get(u)) {
            if (recStack[nbr]) return true;          // back edge -> cycle
            if (!visited[nbr] && dfs(nbr, adj, visited, recStack)) return true;
        }

        recStack[u] = false;  // remove from current path before backtracking
        return false;
    }
}