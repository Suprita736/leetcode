class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String st = "";
        int i = 0;
        while(i < words.length && !st.equals(s)){
            st += words[i++];
            if(st.length() > s.length()) return false; 
            String s1 = s.substring(0,st.length());
            if(!s1.equals(st)) return false;
        }
        if(!st.equals(s)) return false;
        return true;
    }
}