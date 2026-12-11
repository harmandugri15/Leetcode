class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] visited=new boolean[rooms.size()];
        dfs(0,rooms,visited);
        for(boolean b:visited){
            if(!b){
                return false;
            }
        }
        return true;
    }
    public void dfs(int start,List<List<Integer>> rooms,boolean[] visited){
        visited[start]=true;
        for(int i:rooms.get(start)){
            if(!visited[i]){
                dfs(i,rooms,visited);
            }
        }
    }
}