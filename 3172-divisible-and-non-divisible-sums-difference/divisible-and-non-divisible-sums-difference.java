class Solution {
    public int differenceOfSums(int n, int m) {
        int x = 0;
        for(int i=m;i<=n;i+=m) x+=i;
        return (n*(n+1))/2 - 2*(x);
    }
}