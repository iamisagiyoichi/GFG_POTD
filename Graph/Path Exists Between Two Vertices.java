class Solution {
    public boolean checkPath(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();
        boolean[] vis = new boolean[n];

        Stack<Integer> st = new Stack<>();
        st.push(u);
        vis[u] = true;

        while (!st.isEmpty()) {
            int x = st.pop();

            if (x == v) return true;

            for (int y : adj.get(x)) {
                if (!vis[y]) {
                    vis[y] = true;
                    st.push(y);
                }
            }
        }

        return false;
    }
}
