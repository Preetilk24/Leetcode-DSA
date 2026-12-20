class Solution {
    public int lengthOfLastWord(String s) {
        s = s.trim();
        String arr[] = s.split("\\s+");
         int res=0;
         for(int i=arr.length-1;i>=0;i++){
            res=arr[i].length();
            break;
         }
         return res;
    }
}