class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] bulb = new boolean[101];
        for(Integer b : bulbs){
            if(!bulb[b]) bulb[b]=true;
            else bulb[b]=false;
        }
        bulbs.clear();
        for(int i=1;i<=100;i++) if(bulb[i]) bulbs.add(i);
        return bulbs;
    }
}