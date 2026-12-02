class Solution {
    int find(int[] parent,int x) {
        if(parent[x]!=x) {
            parent[x]=find(parent,parent[x]);
        }
        return parent[x];
    }

    void union(int[] parent,int[] rank,int x,int y) {
        int px=find(parent,x);
        int py=find(parent,y);

        if(px==py) return;

        if(rank[px]<rank[py]){
            parent[px]=py;
        } 
        else if(rank[px]>rank[py]){
            parent[py]=px;
        } 
        else{
            parent[py]=px;
            rank[px]++;
        }
    }

    public String smallestStringWithSwaps(String s,List<List<Integer>> pairs) {
        int n=s.length();
        int[] parent=new int[n];
        int[] rank=new int[n];

        for(int i=0;i<n;i++) parent[i]=i;

        for(List<Integer> pair:pairs){
            union(parent,rank,pair.get(0),pair.get(1));
        }

        Map<Integer,PriorityQueue<Character>> map=new HashMap<>();

        for(int i=0;i<n;i++) {
            int root=find(parent,i);
            map.putIfAbsent(root,new PriorityQueue<>());
            map.get(root).offer(s.charAt(i));
        }

        StringBuilder ans=new StringBuilder();

        for(int i=0;i<n;i++) {
            int root=find(parent,i);
            ans.append(map.get(root).poll());
        }

        return ans.toString();
    }
}