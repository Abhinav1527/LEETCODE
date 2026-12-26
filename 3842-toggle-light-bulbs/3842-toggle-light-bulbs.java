class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] vis = new boolean[101];
        for(int bulb : bulbs) {
            vis[bulb] = !vis[bulb];
        }
        List<Integer> ans = new ArrayList<>();
        for(int i=0;i<101;i++) {
            if(vis[i]) {
                ans.add(i);
            }
        }
        return ans;
    }
}