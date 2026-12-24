class Solution {
    public int mySqrt(int n) {
        int start = 0, end = n;
int ans = 0;

while (start <= end) {
    int mid = start + (end - start) / 2;

    if ((long)mid * mid == n) {
        ans = mid;
        break;
    } else if ((long)mid * mid < n) {
        ans = mid;
        start = mid + 1;
    } else {
        end = mid - 1;
    }
}
return ans;
    }
}