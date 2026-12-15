class Solution {
    public boolean isPalindrome(int x) {
        int org=x;
        int res=0;
        while(x>0){
            int dig=x%10;
            res=(res*10)+dig;
            x/=10;
        }
        if(org==res){
            return true;
        }else{
            return false;
        }
        
    }
}