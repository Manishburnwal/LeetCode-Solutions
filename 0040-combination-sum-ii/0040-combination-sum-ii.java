class Solution {
    public List<List<Integer>> combinationSum2(int[] arr, int target) {
        Arrays.sort(arr);
        List<List<Integer>> ans = new ArrayList<>();
        f(0,arr,target,ans,new ArrayList<>());
        return ans;
    }
    public void f(int idx, int[] arr, int target, List<List<Integer>> ans, List<Integer> ds){
         if(target==0){
            ans.add(new ArrayList<>(ds));
            return;
        }
        for(int i=idx;i<arr.length;i++) {
            // skip duplicates
            if(i>idx && arr[i]==arr[i-1]) continue;
            // no need to continue further
            if(arr[i]>target) break;
            ds.add(arr[i]);
            // i+1 because one element can be used only once
            f(i+1,arr,target-arr[i],ans,ds);
            ds.remove(ds.size()-1);
        }
    }
}