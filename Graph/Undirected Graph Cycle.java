class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] vis = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (vis[i]) continue;

            Queue<int[]> q = new LinkedList<>();
            q.offer(new int[]{i, -1});
            vis[i] = true;

            while (!q.isEmpty()) {
                int[] cur = q.poll();
                int u = cur[0], p = cur[1];

                for (int v : adj.get(u)) {
                    if (!vis[v]) {
                        vis[v] = true;
                        q.offer(new int[]{v, u});
                    } else if (v != p) {
                        return true;
                    }
                }
            }
        }

        return false;
    }
}
