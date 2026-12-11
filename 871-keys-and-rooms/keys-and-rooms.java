class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] visited=new boolean[rooms.size()];
        ArrayList<ArrayList<Integer>> arr=new ArrayList<>();
        // for(int i=0;i<rooms.size();i++){
        //     arr.add(new ArrayList<>());
        // }
        // for(int i=0;i<rooms.size();i++){
        //     for(int j=0;j<rooms.get(i).size();j++){
        //         arr.get(i).add(rooms.get(i).get(j));
        //     }
        // }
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