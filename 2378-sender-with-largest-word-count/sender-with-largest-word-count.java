class Solution {
    public String largestWordCount(String[] messages, String[] senders) {
        Map<String,Integer> map = new HashMap<>();
        int n = senders.length;
        for(int i=0;i<n;i++){
            map.put(senders[i],map.getOrDefault(senders[i],0)+messages[i].split(" ").length);
        }
        int max=0;
        String ans = "";
        for(Map.Entry<String,Integer> entry : map.entrySet()) max=Math.max(max,entry.getValue());
        for(Map.Entry<String,Integer> entry : map.entrySet()){
            if(entry.getValue()==max){
                if(ans.equals("")) ans = entry.getKey();
                else ans = ans.compareTo(entry.getKey()) > 0 ? ans : entry.getKey();
            }
        }
        return ans;
    }
}