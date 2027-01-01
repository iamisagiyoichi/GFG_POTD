class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        ArrayList<Integer> v = new ArrayList<>();

        for (int x : arr) {
            int l = 0, r = v.size();

            while (l < r) {
                int m = l + (r - l) / 2;

                if (v.get(m) <= x) l = m + 1;
                else r = m;
            }

            if (l == v.size()) v.add(x);
            else v.set(l, x);
        }

        return v.size();
    }
}
