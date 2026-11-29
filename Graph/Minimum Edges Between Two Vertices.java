class Solution {
    int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();
        int[] d = new int[n];
        Arrays.fill(d, -1);

        Queue<Integer> q = new LinkedList<>();
        q.add(u);
        d[u] = 0;

        while (!q.isEmpty()) {
            int x = q.poll();

            if (x == v) return d[x];

            for (int y : adj.get(x)) {
                if (d[y] == -1) {
                    d[y] = d[x] + 1;
                    q.add(y);
                }
            }
        }

        return -1;
    }
}
