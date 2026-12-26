class Solution {
    static class BIT {
        int n;
        int[] t;
        boolean mx;

        BIT(int n, boolean mx) {
            this.n = n;
            this.mx = mx;
            t = new int[n + 1];
            Arrays.fill(t, mx ? 0 : Integer.MAX_VALUE);
        }

        void update(int i, int v) {
            while (i <= n) {
                if (mx) t[i] = Math.max(t[i], v);
                else t[i] = Math.min(t[i], v);
                i += i & -i;
            }
        }

        int query(int i) {
            int v = mx ? 0 : Integer.MAX_VALUE;

            while (i > 0) {
                if (mx) v = Math.max(v, t[i]);
                else v = Math.min(v, t[i]);
                i -= i & -i;
            }

            return v;
        }
    }

    public int minDeques(int[] arr) {
        int n = arr.length;
        int[] b = arr.clone();
        Arrays.sort(b);

        int[] L = new int[n + 1];
        int[] R = new int[n + 1];
        Arrays.fill(R, Integer.MAX_VALUE);

        BIT mx = new BIT(n, true);
        BIT mn = new BIT(n, false);

        for (int x : arr) {
            int v = Arrays.binarySearch(b, x) + 1;

            L[v] = mx.query(v - 1);

            int p = n - v;
            R[v] = mn.query(p);

            mx.update(v, v);
            mn.update(p, v);
        }

        int ans = 0;
        int l = 1;

        while (l <= n) {
            int r = l, cap = n;

            while (r <= n && r <= cap) {
                if (L[r] >= l)
                    cap = Math.min(cap, R[r] - 1);

                r++;
            }

            ans++;
            l = r;
        }

        return ans;
    }
}
