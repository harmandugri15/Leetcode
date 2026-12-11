class Solution {
    public int findJudge(int n, int[][] trust) {
        int[ ] arr=new int[n+1];
        for(int[] a:trust){
            int jotrustkartahai=a[0];
            int jispetrustkartahai=a[1];

            arr[jotrustkartahai]--;
            arr[jispetrustkartahai]++;
        }
        for(int i=1;i<=n;i++){
            if(arr[i]==n-1){
                return i;
            }
        }
        return -1;
    }
}