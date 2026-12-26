class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length, count = 1;
        boolean check = false;

        int[][] idx = new int[n][2];

        for (int i = 0; i < n; i++) {
            idx[i][0] = arr[i];
            idx[i][1] = i;
        }

        Arrays.sort(idx, (a, b) -> Integer.compare(a[0], b[0]));

        for (int i = 1; i < n; i++) {
            if (idx[i][1] > idx[i - 1][1]) {
                check = true;
            } else if (check) {
                check = false;
                count++;
            }
        }

        return count;
    }
}
