class Solution {
    public int house(int[] nums,int n,int[] dp){
        if(n == 0 || n == 1) return nums[n];
        if(n == 2) return nums[n] + nums[0];
        if(dp[n] != -1) return dp[n];
        return dp[n] = nums[n] + Math.max(house(nums,n-2,dp), house(nums,n-3,dp));
    }
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];
        if(n == 2) return Math.max(nums[0],nums[1]);
        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        // dp[0] = nums[0];dp[1] = nums[1]; dp[2] = nums[0]+nums[2]; 
        // for(int i = 3;i< nums.length;i++){
        //     dp[i] = nums[i] + Math.max(dp[i-2],dp[i-3]);
        // }
        return Math.max(house(nums,n-1,dp),house(nums,n-2,dp));
    }
}