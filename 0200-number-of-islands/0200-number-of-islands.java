class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        boolean[][] vis = new boolean[n][m];
        int count = 0;
        for(int i=0;i<n;i++) {
            for(int j=0;j<m;j++) {
                if(grid[i][j] == '1' && (!vis[i][j])) {
                    count++;
                    bfs(i,j,vis,grid,n,m);
                }
            }
        }
        return count;
    }
    class Pair {
        int i;
        int j;
        Pair(int x,int y) {
            i = x;
            j = y;
        }
    }
    public void bfs(int i,int j,boolean[][] vis,char[][] grid,int n,int m) {
        int[] di = {-1,0,1,0};
        int[] dj = {0,1,0,-1};

        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(i,j));
        vis[i][j] = true;

        while(!q.isEmpty()) {
            Pair cur = q.poll();
            int r = cur.i;
            int c = cur.j;

            for(int k=0;k<4;k++) {
                int rr = cur.i + di[k];
                int cc = cur.j + dj[k];

                if(isValid(rr,cc,n,m) && (!vis[rr][cc]) && (grid[rr][cc] == '1')) {
                    vis[rr][cc] = true;
                    q.offer(new Pair(rr,cc));
                }
            }
        }
    }
    public boolean isValid(int i,int j,int n,int m) {
        return i>=0 && i<n && j>=0 && j<m;
    }
}