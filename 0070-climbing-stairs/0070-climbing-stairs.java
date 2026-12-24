class Solution {
    public int climbStairs(int n) {
        int a=0;
        int b=1;
        int res=0;
        for(int i=0;i<=n;i++){
            res=a+b;
            b=a;
            a=res;
        }
        return a;
    }
}