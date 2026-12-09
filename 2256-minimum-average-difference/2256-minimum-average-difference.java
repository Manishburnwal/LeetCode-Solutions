class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long total=0, prefix=0, min=Long.MAX_VALUE;
        int ans=0;
        for(int x : nums) total+=x;
        for(int i=0;i<n;i++){
            prefix += nums[i];
            long left = prefix / (i+1);
            long right = (i==n-1) ? 0 : (total-prefix)/(n-i-1);
            long diff = Math.abs(left-right);
            if(diff < min){
                min = diff;
                ans = i;
            }
        }
        return ans;
    }
}