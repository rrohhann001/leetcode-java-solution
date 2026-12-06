class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        int currMin=0;
        int currMax=0;
        for(int i=0;i<nums.length;i++){
            currMin+=nums[i];
            currMax+=nums[i];
            max=Math.max(currMax,max);
            min=Math.min(currMin,min);
            if(0>currMax){
                currMax=0;
            }
            if(0<currMin){
                currMin=0;
            }
        }
        return Math.max(max,Math.abs(min));
        
    }
}