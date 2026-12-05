class Solution {
    void dfs(int u, ArrayList<ArrayList<Integer>> adj, boolean[] vis, Stack<Integer> st) {
        vis[u] = true;
        for(int v : adj.get(u)) {
            if(!vis[v]) dfs(v, adj, vis, st);
        }
        st.push(u);
    }

    void dfs2(int u, ArrayList<ArrayList<Integer>> adj, boolean[] vis) {
        vis[u] = true;
        for(int v : adj.get(u)) {
            if(!vis[v]) dfs2(v, adj, vis);
        }
    }

    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] vis = new boolean[n];
        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < n; i++) {
            if(!vis[i]) dfs(i, adj, vis, st);
        }

        ArrayList<ArrayList<Integer>> rev = new ArrayList<>();
        for(int i = 0; i < n; i++) rev.add(new ArrayList<>());

        for(int i = 0; i < n; i++) {
            for(int v : adj.get(i)) {
                rev.get(v).add(i);
            }
        }

        Arrays.fill(vis, false);
        int ans = 0;

        while(!st.isEmpty()) {
            int u = st.pop();
            if(!vis[u]) {
                dfs2(u, rev, vis);
                ans++;
            }
        }

        return ans;
    }
}
