class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double sum=0;
        int i;
        for(i=0;i<k;i++){
            sum+=nums[i];
        }

        double max=sum/k;
        while(i<nums.length){
            sum+=nums[i];
            sum-=nums[i-k];
            max=Math.max(sum/k,max);
            i++;
        }
        return max;
        
    }
}