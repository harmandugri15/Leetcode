import java.util.HashMap;
import java.util.Map;

class Solution {
    public int findMaxLength(int[] nums) {
        Map<Integer, Integer> hmap = new HashMap<>();
        hmap.put(0, -1);

        int maxlen = 0;
        int sum = 0;
        
        for (int i = 0; i < nums.length; i++) {
            if(nums[i]==0){
                sum+=-1;
            }
            else{
                sum+=1;
            }
            if (hmap.containsKey(sum)) {
                int prev = hmap.get(sum);
                maxlen = Math.max(maxlen, i - prev);
            }
            else {
                hmap.put(sum, i);
            }
        }
        
        return maxlen;
    }
}
