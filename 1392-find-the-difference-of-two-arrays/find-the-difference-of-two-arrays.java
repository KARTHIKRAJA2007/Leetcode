class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<List<Integer>> ans = new ArrayList();
        HashSet<Integer> set1 = new HashSet();
        HashSet<Integer> set2 = new HashSet();
        for(int a : nums1) set1.add(a);
        for(int a : nums2) set2.add(a);
        List<Integer> temp1 = new ArrayList();
        for(int a:set1){
            if(!set2.contains(a)) temp1.add(a);
        }
        ans.add(temp1);
        List<Integer> temp2 = new ArrayList();
        for(int a:set2){
            if(!set1.contains(a)) temp2.add(a);
        }
        ans.add(temp2);
        return ans;
    }
}