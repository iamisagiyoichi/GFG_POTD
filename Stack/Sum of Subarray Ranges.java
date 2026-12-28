class Solution {
    public int subarrayRanges(int[] arr) {
        int n = arr.length;
        long ans = 0;
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() && (i == n || arr[st.peek()] < arr[i])) {
                int j = st.pop();
                int l = st.isEmpty() ? -1 : st.peek();
                ans += (long) arr[j] * (j - l) * (i - j);
            }
            st.push(i);
        }

        st.clear();

        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() && (i == n || arr[st.peek()] > arr[i])) {
                int j = st.pop();
                int l = st.isEmpty() ? -1 : st.peek();
                ans -= (long) arr[j] * (j - l) * (i - j);
            }
            st.push(i);
        }

        return (int) ans;
    }
}
