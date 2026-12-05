class Solution {
    public List<List<Integer>> combinationSum3(int k, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        f(1,k,target,ans,new ArrayList<>());
        return ans;
    }
    public void f(int start, int k, int target, List<List<Integer>> ans, List<Integer> ds){
        if(target==0 && ds.size()==k){
            ans.add(new ArrayList<>(ds));
            return;
        }
        if(target<0 || ds.size()>k) return;

        for(int i=start;i<=9;i++){
            ds.add(i);
            f(i+1,k,target-i,ans,ds);
            ds.remove(ds.size()-1);
        }
    }
}