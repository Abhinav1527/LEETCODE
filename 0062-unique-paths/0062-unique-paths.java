class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for(int i=0;i<m;i++) {
            Arrays.fill(dp[i],-1);
        }
        int count = solve(0,0,dp,m,n);
        return count;
    }
    public int solve(int i,int j,int[][] dp,int m,int n) {
        if(i == m-1 && j == n-1) {
            return 1;
        }
        if(dp[i][j] != -1) {
            return dp[i][j];
        }
        int right = 0;
        if(j+1 < n) {
            right = solve(i,j+1,dp,m,n);
        }

        int down = 0;
        if(i+1 < m) {
            down = solve(i+1,j,dp,m,n);
        }

        return dp[i][j] = right + down;
    }
}