class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int prevSubArrLen=0;
        int i=0;
        int result=1;
        while(i<n){
            int j=i;
            while(j+1<n && nums[j]<=nums[j+1]) j++;
            int len=j-i+1;
            // case 1 : increase length by 1
            result = Math.max(result, Math.min(len+1,n));

            // case 2 : explore merging
            if(i>=2){
                boolean changeLeft = nums[i-2]<=nums[i];
                boolean changeCurr = (i+1<n) && (nums[i-1]<=nums[i+1]);
                if(changeLeft || changeCurr){
                    result = Math.max(result,prevSubArrLen+len);
                }
            }
            prevSubArrLen = len;
            i=j+1;
        }
        return result;
    }
}