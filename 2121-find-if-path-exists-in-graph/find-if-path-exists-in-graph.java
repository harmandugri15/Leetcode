class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        boolean[] visited=new boolean[n];
        ArrayList<ArrayList<Integer>> arr=new ArrayList<>();
        for(int i=0;i<n;i++){
            arr.add(new ArrayList<>());
        }
        for(int[] i : edges){
            int u=i[0];
            int v=i[1];
            arr.get(u).add(v);
            arr.get(v).add(u);
        }
        dfs(visited,arr,source,destination);
        return visited[destination];
    }
    public void dfs(boolean[] visited,ArrayList<ArrayList<Integer>> arr,int source,int destination){
        if(source==destination){
            visited[destination]=true;
            return;
        }
        visited[source]=true;
        for(int i:arr.get(source)){
            if(!visited[i]){
                dfs(visited,arr,i,destination);
            }
        }
        
    }
}