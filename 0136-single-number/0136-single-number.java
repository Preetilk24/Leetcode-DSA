class Solution {
    public int singleNumber(int[] nums) {
        int n=nums.length,xorr=0;
        for(int i=0;i<n;i++){
            xorr=xorr ^ nums[i];
        }
        return xorr;
    }
}