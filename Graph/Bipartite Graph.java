class Solution {
    public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] c = new int[n];
        Arrays.fill(c, -1);

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (c[i] != -1) continue;

            q.offer(i);
            c[i] = 0;

            while (!q.isEmpty()) {
                int u = q.poll();

                for (int v : adj.get(u)) {
                    if (c[v] == -1) {
                        c[v] = 1 - c[u];
                        q.offer(v);
                    } 
                    else if (c[v] == c[u]) {
                        return false;
                    }
                }
            }
        }

        return true;
    }
}
