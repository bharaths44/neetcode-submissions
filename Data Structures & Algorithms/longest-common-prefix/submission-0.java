class Solution {
    public String longestCommonPrefix(String[] strs) {
        String ans = "";
        for (int i = 0; i < strs[0].length(); i++) {
            for (String str : strs) {
                if (i == str.length() || str.charAt(i) != strs[0].charAt(i))
                    return ans;
            }
            ans += strs[0].charAt(i);
        }
        return ans;
    }
}