
class Solution {
    public String longestCommonPrefix(String[] str) {

        if (str == null || str.length == 0) {
            return "";
        }
         Arrays.sort(str);
        String s1 = str[0];
        String s2 = str[str.length - 1];

        int i = 0;

        while (i < s1.length() && i < s2.length()) {
            if (s1.charAt(i) == s2.charAt(i)) {
                i++;
            } else {
                break;
            }
        }

        return s1.substring(0, i);
    }
}
