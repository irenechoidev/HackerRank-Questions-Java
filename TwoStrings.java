class Result {
    public static String twoStrings(String s1, String s2) {
        boolean[] arr = new boolean[26];
        for (char c : s1.toCharArray()) {
            arr[c - 'a'] = true;
        }
        for (char c : s2.toCharArray()) {
            if (arr[c - 'a'] == true)
                return "YES";
        }
        return "NO";
    }
}