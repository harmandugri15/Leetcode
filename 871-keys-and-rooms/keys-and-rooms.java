class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] visited=new boolean[rooms.size()];
        ArrayList<ArrayList<Integer>> arr=new ArrayList<>();

        dfs(0,visited,rooms);
        for(boolean v:visited){
            if(!v){
                return false;
            }
        }
        return true;
    }
    public void dfs(int start,boolean[] visited,List<List<Integer>> rooms){
        visited[start]=true;
        for(int i:rooms.get(start)){
            if(!visited[i]){
                dfs(i,visited,rooms);
            }
        }
    }
}