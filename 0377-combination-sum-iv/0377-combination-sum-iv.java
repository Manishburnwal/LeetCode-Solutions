class Solution {
    public int solve(int[] arr, int target, int[] dp){
        if(target==0) return 1;
        if(target<0) return 0;
        if(dp[target]!=-1) return dp[target];
        int ways=0;
        for(int ele : arr){
            ways+=solve(arr,target-ele,dp);
        }
        return dp[target] = ways;
    }
    public int combinationSum4(int[] arr, int target) {
        int[] dp = new int[target+1];
        Arrays.fill(dp,-1);
        return solve(arr,target,dp);
    }
}