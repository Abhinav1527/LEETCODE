class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        boolean[] vis = new boolean[10];
        for(char c : s.toCharArray()) {
            if(Character.isDigit(c)) {
                vis[c-'0'] = true;
            }
        }
        int k = 0;
        for(int i=9;i>=0;i--) {
            if(vis[i]) {
                k++;
                if(k == 2) {
                    return i;
                }
            }
        }
        return -1;
    }
}