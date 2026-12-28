class Solution {
    public int[] numberOfLines(int[] widths, String s) {
        int l=0,sum=0;
        for(char ch : s.toCharArray()){
            if(sum+widths[ch-'a']>100){
                l++;
                sum=0;
            }
            sum+=widths[ch-'a'];
        }
        return new int[]{++l,sum};
    }
}