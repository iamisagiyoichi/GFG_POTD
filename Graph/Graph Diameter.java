class Solution {
    int[] bfs(ArrayList<ArrayList<Integer>> adj, int src) {
        int n = adj.size();
        int[] d = new int[n];
        Arrays.fill(d, -1);

        Queue<Integer> q = new LinkedList<>();
        q.add(src);
        d[src] = 0;

        int u = src;

        while (!q.isEmpty()) {
            int x = q.poll();

            if (d[x] > d[u]) u = x;

            for (int v : adj.get(x)) {
                if (d[v] == -1) {
                    d[v] = d[x] + 1;
                    q.add(v);
                }
            }
        }

        return new int[]{u, d[u]};
    }

    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int[] p = bfs(adj, 0);
        int[] q = bfs(adj, p[0]);

        return q[1];
    }
}
