class Solution {
    public ArrayList<Integer> rotation(int n) {
        ArrayList<Integer> ans = new ArrayList<>();
        int[] bit = new int[n + 1];

        for (int i = 0; i < n; i++)
            ans.add(0);

        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j += j & -j)
                bit[j]++;
        }

        int pos = 0;

        for (int k = 1; k <= n; k++) {
            int m = n - k + 1;
            int idx = (pos + k) % m;

            int p = 0;
            int x = 1 << 17;

            while (x > 0) {
                if (p + x <= n && bit[p + x] < idx + 1) {
                    idx -= bit[p + x];
                    p += x;
                }
                x >>= 1;
            }

            p++;

            ans.set(p - 1, k);

            for (int j = p; j <= n; j += j & -j)
                bit[j]--;

            pos = (pos + k) % m;
        }

        return ans;
    }
}
