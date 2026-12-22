class Solution {
    public int minDeletion(String s, int k) {
        char[] freq = new char[26];
        for(char ch : s.toCharArray()){
            freq[ch-'a']++;
        }
        Arrays.sort(freq);

        int distinct=0;
        for(int ele : freq){
            if(ele>0) distinct++;
        }

        int ans=0;
        int remove=distinct-k;
        for(int i=0;i<26 && remove>0;i++){
            if(freq[i]>0){
                ans+=freq[i];
                remove--;
            }
        }
        return ans;
    }
}