class Solution {
    int m;
    int n;
    int maxRow, maxCol;
    int[][] dirs = {{-1,0},{1,0},{0,1},{0,-1}};
    public int[][] findFarmland(int[][] land) {
        m=land.length;
        n=land[0].length;

        boolean[][] vis = new boolean[m][n];
        List<List<Integer>> ans = new ArrayList<>();

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1 && !vis[i][j]){
                    maxRow=i;
                    maxCol=j;
                    dfs(land,i,j,vis);
                    ans.add(Arrays.asList(i,j,maxRow,maxCol));
                }
            }
        }

        int[][] res = new int[ans.size()][4];
        for(int i=0;i<ans.size();i++) {
            for(int j=0;j<4;j++) {
                res[i][j] = ans.get(i).get(j);
            }
        }
        return res;
    }
    public void dfs(int[][] land, int r, int c, boolean[][] vis) {
        if(r<0 || r>=m || c<0 || c>=n) return;
        if(vis[r][c] || land[r][c]==0) return;
        vis[r][c] = true;
        maxRow = Math.max(maxRow, r);
        maxCol = Math.max(maxCol, c);
        for (int[] d : dirs) {
            dfs(land,r+d[0],c+d[1],vis);
        }
    }
}