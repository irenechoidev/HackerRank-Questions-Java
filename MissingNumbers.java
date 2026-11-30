class Result {
    public static List<Integer> missingNumbers(List<Integer> arr, List<Integer> brr) {
        int[] bucket = new int[101];
        int min = Collections.min(brr);

        for (int n : brr)
            bucket[n - min]++;
        for (int n : arr)
            bucket[n - min]--;

        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < bucket.length; i++) {
            if (bucket[i] > 0)
                res.add(i + min);
        }
        return res;
    }
}