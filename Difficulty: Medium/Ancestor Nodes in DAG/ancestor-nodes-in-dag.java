import java.util.*;

class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(
        ArrayList<ArrayList<Integer>> adj) {

        int v = adj.size();

        // Build reversed adjacency list:
        // if u -> v originally, add u -> v in reverse graph
        ArrayList<ArrayList<Integer>> reverseAdj = new ArrayList<>();
        for (int i = 0; i < v; i++) {
            reverseAdj.add(new ArrayList<>());
        }

        for (int u = 0; u < v; u++) {
            for (int next : adj.get(u)) {
                reverseAdj.get(next).add(u);
            }
        }

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        for (int start = 0; start < v; start++) {
            boolean[] visited = new boolean[v];
            ArrayList<Integer> ancestors = new ArrayList<>();

            dfs(start, reverseAdj, visited, ancestors);

            Collections.sort(ancestors);
            ans.add(ancestors);
        }

        return ans;
    }

    private void dfs(
        int node,
        ArrayList<ArrayList<Integer>> reverseAdj,
        boolean[] visited,
        ArrayList<Integer> ancestors
    ) {
        visited[node] = true;

        for (int parent : reverseAdj.get(node)) {
            if (!visited[parent]) {
                ancestors.add(parent);
                dfs(parent, reverseAdj, visited, ancestors);
            }
        }
    }
}