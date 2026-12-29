class Solution {
    public int minSubsets(int[] arr) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        int ans = 0;

        for (int x : arr) {
            int c = mp.getOrDefault(x, 0) + 1;
            mp.put(x, c);
            ans = Math.max(ans, c);
        }

        return ans;
    }
}
