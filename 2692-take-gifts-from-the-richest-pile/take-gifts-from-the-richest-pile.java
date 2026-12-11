class Solution {
    public long pickGifts(int[] gifts, int k) {
        PriorityQueue<Integer> q = new PriorityQueue(Collections.reverseOrder());
        for(int num : gifts) q.offer(num);
        for(int i=0;i<k;i++){
            int n = q.poll();
            n = (int) Math.sqrt(n);
            q.offer(n);
        }
        long ans = 0;
        while(q.size()!=0) ans+=(long)q.poll();
        return ans;
    }
}