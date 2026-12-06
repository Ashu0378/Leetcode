class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer,List<Integer>> adj=new HashMap<>();

        Map<Integer,Integer> inDeg=new HashMap<>();
        Map<Integer,Integer> outDeg=new HashMap<>();

        Set<Integer> unique=new HashSet<>();

        for(int[] pair:pairs){
            int u = pair[0];
            int v = pair[1];

            adj.computeIfAbsent(u,k->new ArrayList<>()).add(v);

            outDeg.put(u, outDeg.getOrDefault(u, 0) + 1);
            inDeg.put(v, inDeg.getOrDefault(v, 0) + 1);

            unique.add(u);
            unique.add(v);
        }
        int start=pairs[0][0];
        for(int val:unique){
            if(outDeg.getOrDefault(val,0)-inDeg.getOrDefault(val,0) == 1){
                start=val;
                break;
            }
        }

        Stack<Integer> st=new Stack<>();
        List<Integer> path=new ArrayList<>();

        st.push(start);

        while(!st.isEmpty()){
            int top=st.peek();
            if(adj.containsKey(top) && !(adj.get(top).isEmpty())){
                int next=adj.get(top).remove(adj.get(top).size()-1);
                st.push(next);
            }
            else{
                path.add(st.pop());
            }
        }

        Collections.reverse(path);

        int[][] ans=new int[pairs.length][2];

        for(int i=0;i<pairs.length;i++){
            ans[i][0]=path.get(i);
            ans[i][1]=path.get(i+1);
        }
        return ans;
    }
}