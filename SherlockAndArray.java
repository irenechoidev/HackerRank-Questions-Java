class Result {
    public static String balancedSums(List<Integer> arr) {
        int leftSum = 0;

        int total = 0;
        for (int n : arr) {
            total += n;
        }

        for (int i = 0; i < arr.size(); i++) {
            int current = arr.get(i);
            int rightSum = total - current - leftSum;
            if (leftSum == rightSum)
                return "YES";

            leftSum += current;
        }
        return "NO";
    }
}