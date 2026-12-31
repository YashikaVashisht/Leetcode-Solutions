class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer, Integer> adj= new HashMap<>();
        for(int[] edge: edges){
            int u = edge[0];
            int v = edge[1];
            adj.put(u, adj.getOrDefault(u,0)+1);
            adj.put(v, adj.getOrDefault(v,0)+1);
        }

        for(int node : adj.keySet()){
            if(adj.get(node)==edges.length){
                return node;
            }
        }
        return -1;

    }
}