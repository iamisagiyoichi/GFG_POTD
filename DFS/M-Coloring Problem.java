class Solution {
    boolean solve(int u, ArrayList<ArrayList<Integer>> adj, int[] c, int m, int v) {
        if (u == v) return true;

        for (int i = 1; i <= m; i++) {
            boolean ok = true;

            for (int x : adj.get(u)) {
                if (c[x] == i) {
                    ok = false;
                    break;
                }
            }

            if (ok) {
                c[u] = i;

                if (solve(u + 1, adj, c, m, v)) return true;

                c[u] = 0;
            }
        }

        return false;
    }

    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        int v = adj.size();
        int[] c = new int[v];

        return solve(0, adj, c, m, v);
    }
}
