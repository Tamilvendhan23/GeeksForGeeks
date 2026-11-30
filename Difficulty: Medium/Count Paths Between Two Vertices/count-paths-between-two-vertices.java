class Solution {
    static final int MOD = 1_000_000_007;

    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();
        Long[] memo = new Long[n];
        return (int) dfs(adj, u, v, memo);
    }

    private long dfs(ArrayList<ArrayList<Integer>> adj, int node, int v, Long[] memo) {
        if (node == v) return 1;          // found a path
        if (memo[node] != null) return memo[node];  // already computed

        long count = 0;
        for (int next : adj.get(node)) {
            count = (count + dfs(adj, next, v, memo)) % MOD;
        }
        return memo[node] = count;
    }
}