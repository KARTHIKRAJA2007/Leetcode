class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder str = new StringBuilder();
        for(String a : words){
            if(str.length()>s.length()) return false;
            str.append(a);
            if(str.toString().equals(s)) return true;
        }
        return false;
    }
}