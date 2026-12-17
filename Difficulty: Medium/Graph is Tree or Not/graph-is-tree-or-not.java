class Solution {
    public boolean isTree(int V, int[][] edges) {
        if (edges.length != V - 1) return false;

        int[] parent = new int[V];
        for (int i = 0; i < V; i++) parent[i] = i;

        for (int[] e : edges) {
            int a = find(parent, e[0]);
            int b = find(parent, e[1]);
            if (a == b) return false;   // cycle, self-loop, or duplicate edge
            parent[a] = b;
        }
        return true;
    }

    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];  // path compression (halving)
            x = parent[x];
        }
        return x;
    }
}