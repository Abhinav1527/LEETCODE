class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        for(int i=1;i<n;i++) {
            if(edges[i-1][0] == edges[i][0] || edges[i-1][0] == edges[i][1]) {
                return edges[i-1][0];
            }
            if(edges[i-1][1] == edges[i][0] || edges[i-1][1] == edges[i][1]) {
                return edges[i-1][1];
            }
        }
        return -1;
    }
}