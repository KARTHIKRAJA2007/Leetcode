class Solution {
    public boolean threeConsecutiveOdds(int[] arr) {
        int c = 0;
        for(int x : arr){
            if(x%2!=0) c++;
            else c=0;
            if(c>2) return true;
        }
        return false;
    }
}