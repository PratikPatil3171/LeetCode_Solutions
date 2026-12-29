class Solution {
    public int[] applyOperations(int[] nums) {
        
        int n = nums.length;
        ArrayList<Integer>  arr =new ArrayList<>();
        for(int i=0;i<n-1;i++){
            if(nums[i]==nums[i+1]){
                nums[i]*=2;
                nums[i+1]=0;
            }else{
               continue;
            }
        }
        // Arrays.sort(nums);
        int index=-1;
        for(int i=0;i<n;i++){
            if(nums[i]==0){
                index=i;
                break;
            }
        }
        if(index==-1){
            return nums;
        }
        for(int i = index+1;i<n;i++){
            if(nums[i]!=0){
                int temp = nums[i];
                nums[i] = nums[index];
                nums[index] =temp;
                index++;
            }
        }
        return nums;
    }
}