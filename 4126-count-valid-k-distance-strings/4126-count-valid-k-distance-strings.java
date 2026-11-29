class Solution {
    public int countValidStrings(int n, int k) {
        int mod = 1000000007;
        long ans = 1;
        int cnt = n-k;
        while(k-->0) {
            ans = (ans*26)%mod;
        }
        while(cnt-->0) {
            ans = (ans*25)%mod;
        }
        return (int)ans;
    }
}