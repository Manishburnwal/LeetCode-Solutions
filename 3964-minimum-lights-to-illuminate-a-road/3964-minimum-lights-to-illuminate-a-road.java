class Solution {
    public int minLights(int[] arr) {
        int n=arr.length;
        int[] diff = new int[n]; // difference array
        // Apply range updates
        for(int i=0;i<n;i++){
            if(arr[i]>0){
                int l = Math.max(0,i-arr[i]);
                int r = Math.min(n-1,i+arr[i]);
                diff[l]+=1;
                if(r+1<n) diff[r+1] -= 1;
            }
        }

        int cumSum=0;
        int result=0;
        for(int i=0;i<n;i++){
            cumSum += diff[i];
            if(cumSum==0){
                result+=1;
                cumSum+=1;
                int r = Math.min(n-1,i+2);
                if(r+1<n) diff[r+1]-=1;
            }
        }
        return result;
    }
}