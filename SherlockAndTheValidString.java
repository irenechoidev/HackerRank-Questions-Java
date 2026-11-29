class Result {
    public static String isValid(String s) {
        int[] bucket = new int[26];
        for (char c : s.toCharArray()) {
            bucket[c - 'a']++;
        }
        Map<Integer, Integer> map = new HashMap<>();
        for (int n : bucket) {
            if (n > 0)
                map.put(n, map.getOrDefault(n, 0) + 1);
        }

        if (map.size() == 1)
            return "YES";
        if (map.size() > 2)
            return "NO";

        List<Integer> list = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            list.add(entry.getKey());
        }
        int min = Math.min(list.get(0), list.get(1));
        int max = Math.max(list.get(0), list.get(1));
        if (min == 1 && map.get(min) == 1)
            return "YES";
        if (max == min + 1 && map.get(max) == 1)
            return "YES";

        return "NO";
    }
}
