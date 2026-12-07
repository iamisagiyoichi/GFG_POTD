class Solution {
    public int findCheapestCost(int V, int[][] edges, int src, int dst, int k) {
        int[] d = new int[V];
        Arrays.fill(d, Integer.MAX_VALUE);
        d[src] = 0;

        for (int i = 0; i <= k; i++) {
            int[] nd = d.clone();

            for (int[] e : edges) {
                int u = e[0], v = e[1], w = e[2];

                if (d[u] != Integer.MAX_VALUE) {
                    nd[v] = Math.min(nd[v], d[u] + w);
                }
            }

            d = nd;
        }

        return d[dst] == Integer.MAX_VALUE ? -1 : d[dst];
    }
}
