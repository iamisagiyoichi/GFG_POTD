class Solution {
    static final long MOD = 1000000007;

    long power(long a, long b) {
        long r = 1;
        while (b > 0) {
            if ((b & 1) == 1) r = r * a % MOD;
            a = a * a % MOD;
            b >>= 1;
        }
        return r;
    }

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;

        long[] f = new long[n + 1];
        long[] inv = new long[n + 1];

        long p = 1, ip = 1;

        for (int i = 0; i < k; i++) {
            f[i] = arr[i];
            inv[i] = power(arr[i], MOD - 2);
            p = p * f[i] % MOD;
            ip = ip * inv[i] % MOD;
        }

        for (int i = k; i <= n; i++) {
            f[i] = p;
            inv[i] = ip;

            p = p * f[i] % MOD;
            p = p * inv[i - k] % MOD;

            ip = ip * inv[i] % MOD;
            ip = ip * f[i - k] % MOD;
        }

        return (int) f[n];
    }
}
