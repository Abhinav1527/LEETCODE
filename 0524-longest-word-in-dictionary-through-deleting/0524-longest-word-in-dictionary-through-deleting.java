class Solution {
    public String findLongestWord(String s, List<String> dictionary) {
        String ans = "";
        int n = dictionary.size();
        for(int i=0;i<n;i++) {
            if(isSubsequence(s,dictionary.get(i))) {
                if(ans.isEmpty() || ans.length()<dictionary.get(i).length()) {
                    ans = dictionary.get(i);
                }else if(ans.length() == dictionary.get(i).length()){
                    if(ans.compareTo(dictionary.get(i)) > 0) {
                        ans = dictionary.get(i);
                    }
                }
            }
        }
        return ans;
    }
    public boolean isSubsequence(String a,String b) {
        int n = a.length();
        int m = b.length();

        int i = 0;
        int j = 0;

        while(i<n && j<m) {
            if(a.charAt(i) == b.charAt(j)) {
                j++;
            }
            i++;
        }
        return j == m;
    }
}