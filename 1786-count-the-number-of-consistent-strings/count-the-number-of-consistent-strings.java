class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        boolean[] freq = new boolean[26];
        for(char ch:allowed.toCharArray()) freq[ch-'a']=true;
        int ans = 0;
        for(String s : words){
            boolean flag = false;
            for(char ch:s.toCharArray()){
                if(!freq[ch-'a']){
                    flag = true;
                    break;
                }
            }
            if(!flag)
            ans++;
        }
        return ans;
    }
}