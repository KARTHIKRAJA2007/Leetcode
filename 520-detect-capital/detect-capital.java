class Solution {
    public boolean detectCapitalUse(String word) {
        if(word.length()<2) return true;
        boolean cap = false,sml = false;
        for(int i=1;i<word.length();i++){
            char ch = word.charAt(i);
            if(Character.isUpperCase(ch)) cap = true;
            else sml = true;
        }
        if(!cap && sml) return true;
        if(cap && sml) return false;
        char ch = word.charAt(0);
        if(Character.isUpperCase(ch)){
            if(cap && !sml) return true;
            if(!cap && sml) return true;
        }
        else{
            if(!cap && sml) return true;
        }
        return false;
    }
}