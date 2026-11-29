class Solution {
    public int countOpr(int[] nums, int count){
        int min=Integer.MAX_VALUE;
        for(int num : nums){
            if(num!=0 && min>num){
                min=num;
            }
        }

        if(min==Integer.MAX_VALUE){
            return count;
        }

        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                nums[i]=nums[i]-min;
            }
        }
        return countOpr(nums,count+1);
    }
    public int minimumOperations(int[] nums) {
        return countOpr(nums,0);
    }
}