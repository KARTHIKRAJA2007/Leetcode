class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] bulb = new boolean[101];
        for(Integer b : bulbs){
            if(!bulb[b]) bulb[b]=true;
            else bulb[b]=false;
        }
        List<Integer> ans = new ArrayList();
        for(int i=1;i<=100;i++) if(bulb[i]) ans.add(i);
        return ans;
    }
}