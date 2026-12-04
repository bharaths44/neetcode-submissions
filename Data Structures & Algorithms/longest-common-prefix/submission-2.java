class Solution {
    public String longestCommonPrefix(String[] strs) {
        // Sort the strings in lexicographic (dictionary) order.
        // ["flower", "flow", "flight"] becomes ["flight", "flow", "flower"].
        Arrays.sort(strs);

        String first = strs[0];
        String last = strs[strs.length - 1];

        // Strings with the same prefix appear together in sorted order.
        // If "flight" and "flower" both start with "fl", every string
        // between them must also start with "fl".
        int i = 0;

        // Compare characters at the same index in both strings.
        // Stop if either string runs out of characters.
        while (i < first.length() && i < last.length()) {
            // For "flight" and "flower", 'f' and 'l' match.
            // At index 2, 'i' and 'o' differ, so we stop.
            if (first.charAt(i) != last.charAt(i)) {
                break;
            }

            i++;
        }

        // i is the number of matching characters.
        // substring excludes the end index, so substring(0, 2) returns "fl".
        return first.substring(0, i);
    }
}