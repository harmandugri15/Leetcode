class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int currsum=0;
        int left=0;
        int maxsum=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            currsum+=nums[i];
            while(i-left+1>k){
                currsum-=nums[left];
                left++;
            }
            if(i-left+1==k){
                maxsum=Math.max(currsum,maxsum);
            }
        }
        return (double) maxsum/k;
    }
}