class Solution {
    int reachableRooms(int n, int gates[][]) {
        int m = gates.length;
        int[] head = new int[n + 1], nxt = new int[m], to = new int[m];
        java.util.Arrays.fill(head, -1);
        for (int i = 0; i < m; i++) {
            int u = gates[i][0], v = gates[i][1];
            to[i] = v; nxt[i] = head[u]; head[u] = i;
        }
        int[] idx = new int[n + 1], low = new int[n + 1], comp = new int[n + 1];
        boolean[] on = new boolean[n + 1];
        int[] stack = new int[n + 1], cs = new int[n + 1], it = new int[n + 1];
        int sp = 0, timer = 0, cc = 0;
        for (int s = 1; s <= n; s++) {
            if (idx[s] != 0) continue;
            int csp = 0;
            cs[csp++] = s;
            idx[s] = low[s] = ++timer;
            stack[sp++] = s; on[s] = true; it[s] = head[s];
            while (csp > 0) {
                int u = cs[csp - 1];
                if (it[u] != -1) {
                    int e = it[u]; it[u] = nxt[e];
                    int v = to[e];
                    if (idx[v] == 0) {
                        idx[v] = low[v] = ++timer;
                        stack[sp++] = v; on[v] = true; it[v] = head[v];
                        cs[csp++] = v;
                    } else if (on[v]) {
                        low[u] = Math.min(low[u], idx[v]);
                    }
                } else {
                    if (low[u] == idx[u]) {
                        cc++;
                        while (true) {
                            int w = stack[--sp];
                            on[w] = false;
                            comp[w] = cc;
                            if (w == u) break;
                        }
                    }
                    csp--;
                    if (csp > 0) {
                        int p = cs[csp - 1];
                        low[p] = Math.min(low[p], low[u]);
                    }
                }
            }
        }
        boolean[] out = new boolean[cc + 1];
        int[] size = new int[cc + 1];
        for (int u = 1; u <= n; u++) {
            size[comp[u]]++;
            for (int e = head[u]; e != -1; e = nxt[e])
                if (comp[to[e]] != comp[u]) out[comp[u]] = true;
        }
        int sinks = 0, ans = 0;
        for (int c = 1; c <= cc; c++)
            if (!out[c]) { sinks++; ans = size[c]; }
        return sinks == 1 ? ans : 0;
    }
}