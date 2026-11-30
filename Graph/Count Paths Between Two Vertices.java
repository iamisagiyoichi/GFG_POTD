class Solution {
    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size(), mod = 1000000007;
        int[] in = new int[n];
        long[] dp = new long[n];
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            for (int j : adj.get(i)) {
                in[j]++;
            }
        }

        dp[u] = 1;

        for (int i = 0; i < n; i++) {
            if (in[i] == 0) q.offer(i);
        }

        while (!q.isEmpty()) {
            int x = q.poll();

            for (int y : adj.get(x)) {
                dp[y] = (dp[y] + dp[x]) % mod;

                in[y]--;

                if (in[y] == 0) {
                    q.offer(y);
                }
            }
        }

        return (int) dp[v];
    }
}
