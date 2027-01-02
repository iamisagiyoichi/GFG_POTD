class Solution {
    public int countSubarrays(int[] arr, int l, int r) {
        return f(arr, r) - f(arr, l - 1);
    }

    private int f(int[] arr, int x) {
        int ans = 0;
        int cnt = 0;

        for (int v : arr) {
            if (v <= x) cnt++;
            else cnt = 0;

            ans += cnt;
        }

        return ans;
    }
}
