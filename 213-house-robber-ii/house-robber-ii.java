class Solution {
    public int house(int[] nums,int n,int[] dp,int l){
        if(n >= l) return 0;
        if(dp[n] != -1) return dp[n];
        int take = nums[n] + house(nums,n+2,dp,l);
        int skip = house(nums,n+1,dp,l);
        return dp[n] = Math.max(take, skip);
    }
    public int rob(int[] nums) {
        if(nums.length == 1) return nums[0];
        if(nums.length == 2) return Math.max(nums[0], nums[1]);
        int[] dp = new int[nums.length];
        Arrays.fill(dp,-1);
        int l = house(nums, 0, dp, nums.length-1);
        Arrays.fill(dp,-1);
        int r = house(nums, 1, dp, nums.length);
        return Math.max(l, r);
    }
}