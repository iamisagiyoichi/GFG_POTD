class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        int n = adj.size();
        boolean[] vis = new boolean[n];
        Queue<int[]> q = new LinkedList<>();

        q.add(new int[]{0, 0});
        vis[0] = true;

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int u = curr[0];
            int d = curr[1];

            if (u == x) return d;

            for (int v : adj.get(u)) {
                if (!vis[v]) {
                    vis[v] = true;
                    q.add(new int[]{v, d + 1});
                }
            }
        }

        return -1;
    }
}
