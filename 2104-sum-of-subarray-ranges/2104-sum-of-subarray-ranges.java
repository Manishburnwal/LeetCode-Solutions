class Solution {
    public long subArrayRanges(int[] arr) {
        int n=arr.length;
        long sum=0;
        for(int i=0;i<n;i++){
            int largest=arr[i], smallest=arr[i];
            for(int j=i+1;j<n;j++){
                largest=Math.max(largest,arr[j]);
                smallest=Math.min(smallest,arr[j]);
                sum+=largest-smallest;
            }
        }
        return sum;
    }
}