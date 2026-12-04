class Result {
    public static List<Integer> icecreamParlor(int m, List<Integer> arr) {
        List<Integer> res = new ArrayList<>();
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.size(); i++) {
            Integer earlier = map.get(m - arr.get(i));
            if (earlier != null) {
                return Arrays.asList(earlier + 1, i + 1);
            }
            map.put(arr.get(i), i);
        }
        return new ArrayList<>();
    }
}
