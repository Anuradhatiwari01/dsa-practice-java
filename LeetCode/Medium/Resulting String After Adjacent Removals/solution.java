class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();

        for(char ch : s.toCharArray()){
            int n = st.length();

            if( n > 0){
                char top = st.charAt(n-1);

                if(Math.abs(ch - top) == 1 || Math.abs(ch - top) == 25){
                    st.deleteCharAt(n-1);
                    continue;
                }
            }
            st.append(ch);
        }
        return st.toString();
    }
}