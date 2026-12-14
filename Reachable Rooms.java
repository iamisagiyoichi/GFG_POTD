class Solution {
    int reachableRooms(int n, int gates[][]) {
        ArrayList<Integer>[] adj = new ArrayList[n];
        ArrayList<Integer>[] rev = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
            rev[i] = new ArrayList<>();
        }

        for (int[] e : gates) {
            int u = e[0] - 1, v = e[1] - 1;
            adj[u].add(v);
            rev[v].add(u);
        }

        boolean[] vis = new boolean[n];
        ArrayList<Integer> order = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                Stack<Integer> st = new Stack<>();
                Stack<Integer> idx = new Stack<>();
                st.push(i);
                idx.push(0);
                vis[i] = true;

                while (!st.isEmpty()) {
                    int u = st.peek();
                    int k = idx.pop();

                    if (k < adj[u].size()) {
                        idx.push(k + 1);
                        int v = adj[u].get(k);

                        if (!vis[v]) {
                            vis[v] = true;
                            st.push(v);
                            idx.push(0);
                        }
                    } else {
                        st.pop();
                        order.add(u);
                    }
                }
            }
        }

        int[] comp = new int[n];
        Arrays.fill(comp, -1);
        int cnt = 0;

        for (int i = n - 1; i >= 0; i--) {
            int u = order.get(i);

            if (comp[u] == -1) {
                Stack<Integer> st = new Stack<>();
                st.push(u);
                comp[u] = cnt;

                while (!st.isEmpty()) {
                    int x = st.pop();

                    for (int v : rev[x]) {
                        if (comp[v] == -1) {
                            comp[v] = cnt;
                            st.push(v);
                        }
                    }
                }

                cnt++;
            }
        }

        int[] out = new int[cnt];
        int[] sz = new int[cnt];

        for (int i = 0; i < n; i++) sz[comp[i]]++;

        for (int[] e : gates) {
            int u = comp[e[0] - 1];
            int v = comp[e[1] - 1];

            if (u != v) out[u]++;
        }

        int ans = 0, c = 0;

        for (int i = 0; i < cnt; i++) {
            if (out[i] == 0) {
                ans = sz[i];
                c++;
            }
        }

        return c == 1 ? ans : 0;
    }
}
