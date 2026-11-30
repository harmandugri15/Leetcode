class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] arr=new int[nums.length];
        int size=0;
        for(int num:nums){
            int left=0;
            int right=size;

            while(left<right){
                int middle=left+(right-left)/2;
                if(arr[middle]<num){
                    left=middle+1;
                }
                else{
                    right= middle;
                }
            }
            arr[left]=num;
            if(size==left){
                size++;
            }
        }
        return size;
    }
}