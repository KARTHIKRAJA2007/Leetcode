class Solution {
    public int[] sumEvenAfterQueries(int[] nums, int[][] queries) {
        int[] ans = new int[queries.length];
        int even_sum = 0,i=0;
        for(int num:nums) if(num%2==0) even_sum+=num;
        for(int[] num : queries){
            int sum = num[0]+nums[num[1]];
            if(nums[num[1]]%2!=0 && sum%2==0){
                even_sum+=sum;
            }
            else if(nums[num[1]]%2==0 && sum%2==0){
                even_sum+=num[0];
            }
            else if(nums[num[1]]%2==0 && sum%2!=0){
                even_sum-=nums[num[1]];
            }
            nums[num[1]]=sum;
            ans[i++]=even_sum;
        }
        return ans;
    }
}