class Solution {
    public int lengthOfLastWord(String s) {
       s=s.trim();
       int size=0;
       String[] str=s.split("\\s+");
       for(int i=str.length-1;i>=0;i--){
        size=str[i].length();
        break;
       }
       return size;
    }
}