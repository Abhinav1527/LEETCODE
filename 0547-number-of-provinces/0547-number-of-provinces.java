class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] vis = new boolean[n];
        int count = 0;
        for(int i=0;i<n;i++) {
            if(!vis[i]) {
                count++;
                dfs(i,vis,isConnected,n);
            }
        }
        return count;
    }
    public void dfs(int src, boolean[] vis,int[][] graph,int n) {
        vis[src] = true;
        for(int i=0;i<n;i++) {
            if(graph[src][i] == 1 && !vis[i]) {
                vis[i] = true;
                dfs(i,vis,graph,n);
            }
        }
    } 
}