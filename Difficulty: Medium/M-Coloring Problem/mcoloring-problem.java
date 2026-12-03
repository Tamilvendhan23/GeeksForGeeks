class Solution {
    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        int v = adj.size();
        int[] color = new int[v];   // 0 = uncolored, 1..m = assigned color
        return solve(0, adj, color, m);
    }

    // Try to color vertices one by one, starting from vertex `node`
    private boolean solve(int node, ArrayList<ArrayList<Integer>> adj, int[] color, int m) {
        if (node == adj.size())     // all vertices colored successfully
            return true;

        for (int c = 1; c <= m; c++) {
            if (isSafe(node, c, adj, color)) {
                color[node] = c;
                if (solve(node + 1, adj, color, m))
                    return true;
                color[node] = 0;    // backtrack: undo and try next color
            }
        }
        return false;               // no color works for this vertex
    }

    // Check no neighbor of `node` already uses color `c`
    private boolean isSafe(int node, int c, ArrayList<ArrayList<Integer>> adj, int[] color) {
        for (int neighbor : adj.get(node))
            if (color[neighbor] == c)
                return false;
        return true;
    }
}