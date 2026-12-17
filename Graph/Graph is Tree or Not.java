class Solution {
    public boolean isTree(int V, int[][] edges) {
        if (edges.length != V - 1) return false;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        boolean[] vis = new boolean[V];
        Queue<Integer> q = new LinkedList<>();

        q.offer(0);
        vis[0] = true;

        int cnt = 0;

        while (!q.isEmpty()) {
            int u = q.poll();
            cnt++;

            for (int v : adj.get(u)) {
                if (!vis[v]) {
                    vis[v] = true;
                    q.offer(v);
                }
            }
        }

        return cnt == V;
    }
}
