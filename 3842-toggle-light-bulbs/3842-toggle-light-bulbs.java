class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        TreeMap<Integer,Integer> map=new TreeMap<>();
        for(int bulb:bulbs){
            map.put(bulb,map.getOrDefault(bulb,0)+1);
        }
        List<Integer> ans=new ArrayList<>();
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            if(entry.getValue()%2!=0){
                ans.add(entry.getKey());
            }
        }
        return ans;
    }
}