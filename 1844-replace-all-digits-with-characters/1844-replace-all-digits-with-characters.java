class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder(s);
        for(int i=1;i<n;i++) {
            char c = s.charAt(i-1);
            char num = s.charAt(i);
            if((Character.isDigit(num))) {
                shift(sb,c,num,i);
            }
        }
        return sb.toString();
    }
    public void shift(StringBuilder sb,char a,char b,int idx) {
        char next = (char)(a + b - '0');
        sb.setCharAt(idx,next);
    }
}