class Solution {
    public int[] arrayChange(int[] nums, int[][] ope) {
        HashMap<Integer,Integer> hm = new HashMap();
        for(int i=0;i<nums.length;i++) hm.put(nums[i],i);
        for(int[] num : ope){
            int old=num[0];
            int ind=hm.get(old);
            nums[ind]=num[1];
            hm.put(num[1],ind);
        }
        return nums;
    }
}