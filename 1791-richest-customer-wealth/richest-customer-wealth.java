class Solution {
    public int maximumWealth(int[][] accounts) {
        int max = 0;
        for(int[] num : accounts){
            int sum = 0;
            for(int x : num) sum+=x;
            max=Math.max(max,sum);
        }
        return max;
    }
}