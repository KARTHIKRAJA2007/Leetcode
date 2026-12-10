class Solution {
    public boolean wordPattern(String p, String s) {
        String[] str = s.split(" ");
        if(p.length()!=str.length) return false;
        Map<Character,String> hm = new HashMap();
        HashSet<String> set = new HashSet();
        for(int i=0;i<p.length();i++){
            char ch = p.charAt(i);
            if(hm.containsKey(ch) && !hm.get(ch).equals(str[i])) return false;
            else if(!hm.containsKey(ch) && set.contains(str[i])) return false;
            else if(!hm.containsKey(ch)){
                hm.put(ch,str[i]);
                set.add(str[i]);
            }
        }
        return true;
    }
}