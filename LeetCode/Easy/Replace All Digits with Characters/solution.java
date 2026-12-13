class Solution {
    public String replaceDigits(String s) {
        StringBuilder st = new StringBuilder();

        for(int i = 0; i < s.length(); i+=2){
            char ch = s.charAt(i);
            st.append(ch);
            if(i+1 < s.length()){
                char next = s.charAt(i+1);
                char sh = shift(ch, next);
                st.append(sh);
            }
        }
        return st.toString();
    }
    private char shift(char c, char x){
        int n = x - '0';
        char nextChar = (char)(c + n);
        return nextChar;
    }
}