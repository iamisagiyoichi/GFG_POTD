class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] vis = new int[n];
        int[] path = new int[n];

        for (int i = 0; i < n; i++) {
            if (vis[i] == 0 && dfs(i, adj, vis, path)) return true;
        }

        return false;
    }

    boolean dfs(int u, ArrayList<ArrayList<Integer>> adj, int[] vis, int[] path) {
        vis[u] = 1;
        path[u] = 1;

        for (int v : adj.get(u)) {
            if (vis[v] == 0) {
                if (dfs(v, adj, vis, path)) return true;
            } else if (path[v] == 1) {
                return true;
            }
        }

        path[u] = 0;
        return false;
    }
}
