class Solution {
    public int reverse(int n){
        int rev=0;
        while(n!=0){
            int digit=n%10;
            rev=rev*10+digit;
            n/=10;
        }
        return rev;
    }
    public int findMirrorException(int[] nums) {
        int n=nums.length;
        Set<Integer> set = new HashSet<>();
        for(int ele : nums) set.add(ele);
        for(int ele : nums){
            if(!set.contains(reverse(ele))) return ele;
        }
        return -1;
    }
}