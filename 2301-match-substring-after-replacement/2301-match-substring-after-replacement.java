class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character,Set<Character>> map=new HashMap<>();
        for(char[] ch:mappings){
            map.computeIfAbsent(ch[0],k->new HashSet<>()).add(ch[1]);
        }
        int n=sub.length();
        int m=s.length();
        
        for(int i=0;i<=m-n;i++){
            boolean matched=true;
            for(int j=0;j<n;j++){
                char target=s.charAt(i+j);
                char subChar=sub.charAt(j);
                boolean canMatch=false;
                if(subChar==target || (map.containsKey(subChar) && map.get(subChar).contains(target))){
                    canMatch=true;
                }
                if(!canMatch){
                    matched=false;
                    break;
                }
            }
            if(matched) return true;
        }
        return false;
    }
}