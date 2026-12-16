class Solution {
    public String convertToTitle(int columnNumber) {
        StringBuilder st = new StringBuilder();

        while(columnNumber > 0){
            columnNumber--;
            st.append((char)('A'+columnNumber % 26));
            columnNumber /= 26;
        }
        return st.reverse().toString();
    }
}