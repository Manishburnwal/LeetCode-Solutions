class Solution {
    public int minimumBuckets(String s) {
        int n=s.length();
        int cnt=0,i=0;
        while(i<n){
            if(s.charAt(i)=='H'){
                if(i+1<n && s.charAt(i+1)=='.'){
                    cnt++;
                    i+=3;
                }
                else if(i-1>=0 && s.charAt(i-1)=='.'){
                    cnt++;
                    i+=1;
                }
                else return -1;
            }
            else i++;
        }
        return cnt;
    }
}