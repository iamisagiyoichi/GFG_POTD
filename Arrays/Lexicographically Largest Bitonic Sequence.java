class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        int d = r - l;

        if (n > 2 * d + 1) return new int[]{-1};

        int a = Math.max(1, n - 1 - d);
        int[] ans = new int[n];
        int k = 0;

        for (int i = r - a; i <= r; i++) {
            ans[k++] = i;
        }

        for (int i = r - 1; i >= r - (n - 1 - a); i--) {
            ans[k++] = i;
        }

        return ans;
    }
}
