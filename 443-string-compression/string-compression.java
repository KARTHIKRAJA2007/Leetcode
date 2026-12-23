class Solution {
    public int compress(char[] chars) {
        int c = 0;
        char ch = chars[0];
        StringBuilder s = new StringBuilder();
        for(int i = 0;i<chars.length;i++){
            if(ch==chars[i]){
                c++;
            }
            else if(c==1){
                s.append(ch);
                ch = chars[i];
                c=1;
            }
            else{
                s.append(ch);
                s.append(c);
                ch = chars[i];
                c=1;
            }
        }
        if(c==1) s.append(ch);
        else {s.append(ch);s.append(c);}
        int ans = 0;

        for(ans=0;ans<s.length();ans++){
            chars[ans]=s.charAt(ans);
        }
        return ans;
    }
}