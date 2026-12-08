class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        return f(nums,goal) - f(nums,goal-1);
    }
    public int f(int[] nums, int goal){
        int n=nums.length;
        if(goal<0) return 0;
        int l=0, r=0, sum=0, cnt=0;
        while(r<n){
            sum+=nums[r];
            while(sum>goal){
                sum-=nums[l];
                l++;
            }
            cnt += r-l+1;
            r++;
        }
        return cnt;
    }
}