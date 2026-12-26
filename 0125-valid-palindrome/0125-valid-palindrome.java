class Solution {
    public boolean isPalindrome(String s) {

        String res = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        StringBuffer sb = new StringBuffer();

        for (int i = res.length() - 1; i >= 0; i--) {
            sb.append(res.charAt(i));
        }

        if (res.equals(sb.toString())) {
            return true;
        }

        return false;
    }
}