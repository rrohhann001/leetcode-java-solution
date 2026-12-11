class Solution {
    public int maximumProduct(int[] nums) {
        if(nums.length==3){
            return nums[0]*nums[1]*nums[2];
        }
        Arrays.sort(nums);
        int n=nums.length-1;
        if((nums[0]*nums[1])>(nums[n-2]*nums[n-1])){
            if(nums[n]>0){
                return nums[0]*nums[1]*nums[n];
            }
            else{
                return nums[n]*nums[n-1]*nums[n-2];
            }
            
        }
        return nums[n]*nums[n-1]*nums[n-2];



        
    }
}