class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();
        int unique=0;
        for(char ch:s.toCharArray()){
            if(!map.containsKey(ch)) unique++;
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        if(unique<=k) return 0;
        ArrayList<Integer> list=new ArrayList<>();
        for(Integer value:map.values()){
            list.add(value);
        }
        Collections.sort(list);
        int ans=0;
        int n=unique-k;
        for(int i=0;i<n;i++){
            ans+=list.get(i);
        }
        return ans;
    }
}