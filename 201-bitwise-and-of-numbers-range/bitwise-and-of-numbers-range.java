class Solution {
    public int rangeBitwiseAnd(int left, int right) {
        int ans = 0;
        for(int i=0;i<32;i++) {
            int l = (left >> i) & 1;
            int r = (right >> i) & 1;
            if((l & r) == 1 && (right - left) <= (Math.pow(2, i))) {
                ans += Math.pow(2, i);
            }
        }
        return ans;
    }
}