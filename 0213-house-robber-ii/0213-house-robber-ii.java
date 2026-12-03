class Solution {
    public int helper(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp,0);
        if (nums.length==1) return nums[0];
        dp[0]=nums[0];
        dp[1] = Math.max(nums[0],nums[1]);
        for(int i=2;i<nums.length;i++) {
            dp[i] = Math.max(dp[i-1],nums[i]+dp[i-2]);
        }
        return dp[nums.length-1];
    }
    public int rob(int[] nums) {
        if (nums.length==1) return nums[0];
        if (nums.length==2) return Math.max(nums[0],nums[1]);
        int[] a = new int[nums.length-1];
        for(int i=0;i<nums.length-1;i++) a[i]=nums[i];
        int[] b = new int[nums.length-1];
        for(int i=1;i<nums.length;i++) b[i-1]=nums[i];
        return Math.max(helper(a),helper(b));
    }
}