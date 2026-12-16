class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size(), odd = 0;
        boolean[] vis = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (adj.get(i).size() % 2 == 1)
                odd++;
        }

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (!adj.get(i).isEmpty()) {
                q.add(i);
                vis[i] = true;
                break;
            }
        }

        while (!q.isEmpty()) {
            int u = q.poll();

            for (int v : adj.get(u)) {
                if (!vis[v]) {
                    vis[v] = true;
                    q.add(v);
                }
            }
        }

        for (int i = 0; i < n; i++) {
            if (!adj.get(i).isEmpty() && !vis[i])
                return 0;
        }

        if (odd == 0)
            return 2;

        if (odd == 2)
            return 1;

        return 0;
    }
}
