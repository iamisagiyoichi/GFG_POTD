class Solution {
    public int longestEqualK(int[] arr, int k) {
        int n = arr.length;
        int l = 0, ans = 0;
        long sum = 0;
        Deque<Integer> dq = new ArrayDeque<>();

        for (int r = 0; r < n; r++) {
            sum += arr[r];

            while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[r])
                dq.pollLast();

            dq.offerLast(r);

            while (1L * (r - l + 1) * arr[dq.peekFirst()] - sum > k) {
                sum -= arr[l];

                if (dq.peekFirst() == l)
                    dq.pollFirst();

                l++;
            }

            ans = Math.max(ans, r - l + 1);
        }

        return ans;
    }
}
