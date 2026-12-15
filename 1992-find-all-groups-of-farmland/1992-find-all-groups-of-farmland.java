class Solution {
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;

        List<List<Integer>> l = new ArrayList<>();
        boolean[][] vis = new boolean[n][m];

        for(int i=0;i<n;i++) {
            for(int j=0;j<m;j++) {
                if((land[i][j] == 1) && (!vis[i][j])) {
                    bfs(i,j,vis,land,l,n,m);
                }
            }
        }

        int[][] ans = new int[l.size()][4];
        for(int i=0;i<l.size();i++) {
            for(int j=0;j<4;j++) {
                ans[i][j] = l.get(i).get(j);
            }
        }
        return ans;
    }
    class Pair {
        int tl;
        int br;
        Pair(int tl,int br) {
            this.tl = tl;
            this.br = br;
        }
    }
    public void bfs(int i,int j,boolean[][] vis,int[][] land,List<List<Integer>> l,int n,int m) {
        int[] di = {-1,0,1,0};
        int[] dj = {0,1,0,-1};

        List<Integer> temp = new ArrayList<>();
        Queue<Pair> q = new LinkedList<>(); 
        q.offer(new Pair(i,j));
        vis[i][j] = true;

        int x = i;
        int y = j;

        while(!q.isEmpty()) {
            Pair cur = q.poll();
            int t = cur.tl;
            int b = cur.br;

            x = Math.max(x,t);
            y = Math.max(y,b);
            for(int k=0;k<4;k++) {
                int tc = t + di[k];
                int bc = b + dj[k];
                if((isValid(tc,bc,n,m)) && (!vis[tc][bc]) && land[tc][bc] == 1) {
                    vis[tc][bc] = true;
                    q.offer(new Pair(tc,bc));
                }
            }
        }
        temp.add(i);
        temp.add(j);
        temp.add(x);
        temp.add(y);

        l.add(temp);
    }
    public boolean isValid(int i,int j,int n,int m) {
        return i>=0 && i<n && j>=0 && j<m;
    }
}