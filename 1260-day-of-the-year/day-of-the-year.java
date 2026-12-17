class Solution {
    public int dayOfYear(String date) {
        int year=0,mon=0,d=0;
        for(int i=0;i<date.length();i++){
            char ch = date.charAt(i);
            if(ch=='-') continue;
            if(i<4) year=year*10+(ch-'0');
            else if(i<7) mon=mon*10+(ch-'0');
            else d=d*10+(ch-'0');
        }
        int[] arr={31,(year%400==0 || (year%4==0 && year%100!=0)) ? 29:28,31,30,31,30,31,31,30,31,30,31};
        int ans = 0;
        for(int i=0;i<mon-1;i++) ans+=arr[i];
        return ans+d;
    }
}