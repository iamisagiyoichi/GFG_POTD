class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size();
        int ans = Integer.MAX_VALUE;

        for (int u = 0; u < n; u++) {
            for (ArrayList<Integer> e : adj.get(u)) {
                int v = e.get(0), w = e.get(1);

                if (u > v) continue;

                int[] dist = new int[n];
                Arrays.fill(dist, Integer.MAX_VALUE);

                PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

                dist[u] = 0;
                pq.offer(new int[]{0, u});

                while (!pq.isEmpty()) {
                    int[] cur = pq.poll();
                    int d = cur[0], x = cur[1];

                    if (d != dist[x]) continue;
                    if (d >= ans - w) continue;

                    for (ArrayList<Integer> t : adj.get(x)) {
                        int y = t.get(0), wt = t.get(1);

                        if ((x == u && y == v && wt == w) ||
                            (x == v && y == u && wt == w)) continue;

                        if (d + wt < dist[y]) {
                            dist[y] = d + wt;
                            pq.offer(new int[]{dist[y], y});
                        }
                    }
                }

                if (dist[v] != Integer.MAX_VALUE) {
                    ans = Math.min(ans, dist[v] + w);
                }
            }
        }

        return ans;
    }
}
