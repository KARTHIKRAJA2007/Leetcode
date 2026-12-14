class Solution {
    public boolean isGood(int[] nums) {
        HashSet<Integer> set = new HashSet();
        boolean flag = false;
        for(int num : nums){
            if(num==nums.length-1 && !set.add(num)) flag = true;
            set.add(num);
        }
        for(int i=1;i<nums.length;i++){
            if(!set.contains(i)) return false;
        }
        return flag == true;
    }
}