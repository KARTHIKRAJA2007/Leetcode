class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(char ch : s.toCharArray()){
            freq[ch-'a']++;
        }
        Arrays.sort(freq);
        int c =0;
        for(int i=0;i<26;i++){
            if(freq[i]!=0) c++;
        }
        if(c<=k) return 0;
        int ans= 0 ;
        for(int i:freq){
            if(i==0) continue;
            ans+=i;
            c--;
            if(c<=k) return ans;
        }
        return ans;
    }
}