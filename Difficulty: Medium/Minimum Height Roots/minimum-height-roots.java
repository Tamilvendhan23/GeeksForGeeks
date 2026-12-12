class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        ArrayList<Integer> res = new ArrayList<>();
        if (n == 1) {
            res.add(0);
            return res;
        }

        int[] deg = new int[n];
        ArrayDeque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            deg[i] = adj.get(i).size();
            if (deg[i] == 1) q.add(i);
        }

        int remaining = n;
        while (remaining > 2) {
            int size = q.size();
            remaining -= size;
            for (int i = 0; i < size; i++) {
                int leaf = q.poll();
                for (int nb : adj.get(leaf)) {
                    if (--deg[nb] == 1) q.add(nb);
                }
            }
        }

        res.addAll(q);
        return res;
    }
}