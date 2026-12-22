class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length, n = grid[0].length,c=0;
        int[][] vis = new int[m][n];
        Queue<int[]> q = new LinkedList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2){
                    q.add(new int[]{i,j});
                    vis[i][j]=1;
                }
                if(grid[i][j]==1) c++;
            }
        }
        if(c==0) return 0;
        int ans= 0;
        while(!q.isEmpty()){
            ans++;
            int len = q.size();
            for(int i=0;i<len;i++){
                int[] node = q.poll();
                int a = node[0] , b = node[1];
                if(a-1>=0 && b>=0 && a-1<m && b<n && vis[a-1][b]==0 && grid[a-1][b]!=0){
                    q.add(new int[]{a-1,b});
                    vis[a-1][b]=1;
                    c--;
                }
                if(a+1>=0 && b>=0 && a+1<m && b<n && vis[a+1][b]==0 && grid[a+1][b]!=0){
                    q.add(new int[]{a+1,b});
                    vis[a+1][b]=1;
                    c--;
                }
                if(a>=0 && b-1>=0 && a<m && b-1<n && vis[a][b-1]==0 && grid[a][b-1]!=0){
                    q.add(new int[]{a,b-1});
                    vis[a][b-1]=1;
                    c--;
                }
                if(a>=0 && b+1>=0 && a<m && b+1<n && vis[a][b+1]==0 && grid[a][b+1]!=0){
                    q.add(new int[]{a,b+1});
                    vis[a][b+1]=1;
                    c--;
                }
            }
        }
        return c==0 ? ans-1 : -1;
    }
}