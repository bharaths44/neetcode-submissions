class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] arr = s.toCharArray();
            char[] count = new char[26];
            for (char c : arr) {
                count[c - 'a']++;
            }
            String key = String.valueOf(count);
            if (map.containsKey(key))
                map.get(key).add(s);

            else {
                List<String> l = new ArrayList<>();
                l.add(s);
                map.put(key, l);
            };
        }
        List<List<String>> list = new ArrayList<>();
        for (List<String> l : map.values()) {
            list.add(l);
        }
        return list;
    }
}
