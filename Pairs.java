class Result {
    public static int pairs(int k, List<Integer> arr) {
        int res = 0;

        Set<Integer> set = new HashSet<>();
        for (int n : arr) {
            set.add(n);
        }

        for (int n : arr) {
            if (set.contains(n + k)) {
                res += 1;
            }
        }
        return res;
    }
}