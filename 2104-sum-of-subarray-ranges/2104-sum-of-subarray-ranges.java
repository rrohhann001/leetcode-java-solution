class Solution {
    public long subArrayRanges(int[] nums) {
        //brute force
        long ans=0;
        for(int i=0;i<nums.length;i++){
            int max=nums[i];
            int min=nums[i];
            for(int j=i+1;j<nums.length;j++){
                if(max<nums[j]){
                    max=nums[j];
                }
                else if(min>nums[j]){
                    min=nums[j];
                }
                ans+=max-min;
            }
        }
        return ans;
        
    }
}