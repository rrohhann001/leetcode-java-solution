class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum=0;
        int i;
        for(i=0;i<k;i++){
            sum+=nums[i];
        }

        // double max=sum/k;
        int max=sum;
        while(i<nums.length){
            sum+=nums[i];
            sum-=nums[i-k];
            // max=Math.max(sum/k,max); agar ye karta hun to jyada time lagega
            max=Math.max(sum,max);
            i++;
        }
        return (double)max/k;
        
    }
}