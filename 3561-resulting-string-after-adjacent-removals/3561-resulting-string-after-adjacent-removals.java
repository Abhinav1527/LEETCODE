class Solution {
    public String resultingString(String s) {
        int n = s.length();
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            if (st.isEmpty()) {
                st.push(s.charAt(i));
            } else {
                int value = Math.abs((st.peek() - 'a') - (s.charAt(i) - 'a'));
                if (value == 1 || value == 25) {
                    st.pop();
                }else{
                    st.push(s.charAt(i));
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for (char c : st) {
            sb.append(c);
        }

        return sb.toString();
    }
}