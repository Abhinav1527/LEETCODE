class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];
        for(char c : s.toCharArray()) {
            freq[c-'a']++;
        }
        Arrays.sort(freq);
        int c = 0;
        for(int i=25;i>=0;i--) {
            if(k>0 && freq[i] > 0) {
                k--;
            }else if(k==0 && freq[i] > 0) {
                c += freq[i];
            }
        }
        return c;
    }
}