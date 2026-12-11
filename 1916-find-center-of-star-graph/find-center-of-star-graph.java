class Solution {
    public int findCenter(int[][] edges) {
        int[] conn=new int[edges.length+2];
        for(int[] i:edges){
            int a=i[0];
            int b=i[1];

            conn[a]++;
            conn[b]++;
        }
        for(int i=0;i<conn.length;i++){
            if(conn[i]==edges.length){
                return i;
            }
        }
        return -1;
    }
}