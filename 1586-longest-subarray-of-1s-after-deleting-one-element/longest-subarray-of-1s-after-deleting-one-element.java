class Solution {
    public int longestSubarray(int[] nums) {
        int left = 0;
        int[] arr = {0,0};
        int ans=0;
        for(int right=0;right<nums.length;right++){
            int num = nums[right];
            if(num==0) arr[0]++;
            else arr[1]++;
            while(arr[0]>1){
                arr[nums[left++]]--;
            }
            ans=Math.max(ans,arr[1]);
        }
        if(arr[1]==nums.length) return ans-1;
        return ans;
    }
}