class Solution {
    public double extremumRatioSum(int[] nums) {
        int n=nums.length;
        double sum=0;
        for(int i=0;i<n;i++){
            int mini=Integer.MAX_VALUE;
            int maxi=Integer.MIN_VALUE;
            for(int j=i;j<n;j++){
                mini=Math.min(mini,nums[j]);
                maxi=Math.max(maxi,nums[j]);
                sum+=(double)maxi/mini;
            }
        }
        return sum;
    }
}