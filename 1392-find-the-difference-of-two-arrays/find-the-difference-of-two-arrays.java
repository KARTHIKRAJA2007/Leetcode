class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<List<Integer>> ans = new ArrayList();
        HashSet<Integer> set1 = new HashSet();
        HashSet<Integer> set2 = new HashSet();
        HashSet<Integer> an = new HashSet();
        for(int a : nums1) set1.add(a);
        for(int a : nums2) set2.add(a);
        List<Integer> temp = new ArrayList();
        for(int a:nums1){
            if(!set2.contains(a)) an.add(a);
        }
        ans.add(new ArrayList(an));
        an.clear();
        for(int a:nums2){
            if(!set1.contains(a)) an.add(a);
        }
        ans.add(new ArrayList(an));
        return ans;
    }
}