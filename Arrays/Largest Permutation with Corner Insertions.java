class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        int n = arr.length;
        int firstEl = arr[0];

        ArrayList<Integer> prev = new ArrayList<>();
        ArrayList<Integer> next = new ArrayList<>();
        ArrayList<Integer> result = new ArrayList<>();

        prev.add(firstEl);

        for (int i = 1; i < n; ++i) {
            if (prev.size() > 0 && arr[i] >= prev.get(prev.size() - 1))
                prev.add(arr[i]);
            else
                next.add(arr[i]);
        }

        for (int i = 0; i < prev.size(); ++i) {
            result.add(prev.get(prev.size() - i - 1));
        }

        for (int i = 0; i < next.size(); ++i) {
            result.add(next.get(i));
        }

        return result;
    }
}
