class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int[] a = new int[n + 1];

        for (int[] v : intervals) {
            int l = v[0], r = v[1], c = v[2];
            a[l] += c;
            a[r + 1] -= c;
        }

        int[] ans = new int[n];
        ans[0] = a[0];

        for (int i = 1; i < n; i++) {
            ans[i] = ans[i - 1] + a[i];
        }

        return ans;
    }
}
