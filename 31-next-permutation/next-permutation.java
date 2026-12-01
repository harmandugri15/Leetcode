class Solution {
    public void nextPermutation(int[] nums) {
        int pivot=-1;
        for(int i=nums.length-2;i>=0;i--){
            if(nums[i]<nums[i+1]){
                pivot=i;
                break;
            }
        }
        if(pivot!=-1){
            for(int i=nums.length-1;i>=0;i--){
                if(nums[i]>nums[pivot]){
                    swap(i,pivot,nums);
                    break;
                }
            }
        }
        reverse(pivot+1,nums.length-1,nums);
    }
    public void swap(int a,int b,int[] arr){
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
    }
    public void reverse(int a,int b,int[] arr){
        int left=a;
        int right=b;
        while(left<right){
            swap(left,right,arr);
            left++;
            right--;
        }
    }
}