
class Solution {
    public String resultingString(String s) {

        StringBuilder st = new StringBuilder();

        for (char c : s.toCharArray()) {

            if (st.length() > 0) {

                char last = st.charAt(st.length() - 1);

                int diff = Math.abs(c - last);

                if (diff == 1 || diff == 25) {
                    st.deleteCharAt(st.length() - 1);
                    continue;
                }
            }

            st.append(c);
        }

        return st.toString();
    }
}
