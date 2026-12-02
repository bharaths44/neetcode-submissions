class Solution {
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();

        for (String s : strs) {
            sb.append(s.length());
            sb.append('%');
            sb.append(s);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        int index = 0;

        while (index < str.length()) {
            int delimiterIndex = str.indexOf('%', index);
            int length = Integer.parseInt(str.substring(index, delimiterIndex));

            int start = delimiterIndex + 1;
            int end = start + length;

            list.add(str.substring(start, end));
            index = end;
        }

        return list;
    }
}