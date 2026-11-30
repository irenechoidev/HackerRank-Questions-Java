class Result {
    public static String highestValuePalindrome(String s, int n, int k) {
        char[] arr = s.toCharArray();
        boolean[] changed = new boolean[s.length()];
        int start = 0;
        int end = s.length() - 1;
        while (start < end) {
            if (arr[start] != arr[end]) {
                char bigger = (char) (Math.max(arr[start], arr[end]));
                arr[start] = bigger;
                arr[end] = bigger;
                changed[start] = true;
                k -= 1;
            }
            start += 1;
            end -= 1;
        }

        if (0 > k)
            return "-1";

        start = 0;
        end = s.length() - 1;
        while (start <= end) {
            if (start == end && k > 0) {
                arr[start] = '9';
            } else if (arr[start] != '9') {
                int cost = changed[start] ? 1 : 2;
                if (k >= cost) {
                    arr[start] = '9';
                    arr[end] = '9';
                    k -= cost;
                }
            }
            start += 1;
            end -= 1;
        }
        return String.valueOf(arr);
    }
}