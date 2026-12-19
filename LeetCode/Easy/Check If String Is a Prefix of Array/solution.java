class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder st = new StringBuilder();
        
        for(String str : words){
            st.append(str);
            if(st.toString().equals(s)){
                return true;
            }
        }
        return false;
    }
}