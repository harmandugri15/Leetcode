class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k<=1){
            return 0;
        }
        int left=0;
        int count=0;
        int currpro=1;
        for(int i=0;i<nums.length;i++){
            currpro*=nums[i];
            while(left<=i && currpro>=k){
                currpro/=nums[left];
                left++;
            }
            count+=i-left+1;
        }
        return count;
    }
}