class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            ans.add(new ArrayList<>());
        }

        for(int i = 0; i < n; i++) {
            boolean[] vis = new boolean[n];
            Queue<Integer> q = new LinkedList<>();

            q.offer(i);
            vis[i] = true;

            while(!q.isEmpty()) {
                int u = q.poll();

                for(int v : adj.get(u)) {
                    if(!vis[v]) {
                        vis[v] = true;
                        ans.get(v).add(i);
                        q.offer(v);
                    }
                }
            }
        }

        return ans;
    }
}
