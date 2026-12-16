class Solution {
    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;
        boolean[][] vis = new boolean[n][m];
        for(int i=0;i<n;i++) {
            for(int j=0;j<m;j++) {
                if(helper(board,vis,i,j,new StringBuilder(),n,m,word)) {
                    return true;
                }
            }
        }
        return false;
    }
    public boolean helper(char[][] board,boolean[][] vis,int i,int j,StringBuilder sb,int n,int m,String target) {

        int[] di = {-1,0,1,0};
        int[] dj = {0,1,0,-1};

        if((!isValid(i,j,n,m)) || (vis[i][j])) {
            return false;
        }

        if(board[i][j] != target.charAt(sb.length())) {
            return false;
        }
        sb.append(board[i][j]);

        if(sb.length() == target.length()) {
            return true;
        }

        vis[i][j] = true;
        for(int k=0;k<4;k++) {
            int rr = i+di[k];
            int cc = j+dj[k];
            if(helper(board,vis,rr,cc,sb,n,m,target)) {
                return true;
            }
        }
        vis[i][j] = false;
        sb.deleteCharAt(sb.length()-1);

        return false;
    }
    public boolean isValid(int i,int j,int n,int m) {
        return i>=0 && i<n && j>=0 && j<m;
    }
}