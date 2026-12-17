class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        int runningSum=0;
        HashMap<Integer,Integer> hmap=new HashMap<>();
        hmap.put(0,-1);
        for(int i=0;i<nums.length;i++){
            runningSum+=nums[i];
            int remainder=runningSum%k;
            if(hmap.containsKey(remainder)){
                if(i-hmap.get(remainder)>=2){
                    return true;
                }
            }
            else{
                hmap.put(remainder,i);
            }
        }
        return false;
    }
}