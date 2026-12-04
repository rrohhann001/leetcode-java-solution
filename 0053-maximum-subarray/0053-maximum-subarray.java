class Solution {
    public int maxSubArray(int[] nums) {
        //brute force
        //time limeit exceeded
        // int ans=Integer.MIN_VALUE;
        // int n=nums.length;
        // for(int i=0;i<n;i++){
        //     int sum=0;
        //     for(int j=i;j<n;j++){
        //         sum+=nums[j];
        //         if(sum>ans){
        //             ans=sum;
        //         }
        //     }
        // }
        // return ans;

        //approch 2 optimized, Kadan's algo
        //dobra dekhna hai jyada majh mai nahi aaya
        // int currSum=nums[0];
        // int maxSum=nums[0];
        // int n=nums.length;
        // for(int i=1;i<n;i++){
        //     currSum=Math.max(currSum+nums[i],nums[i]);
        //     maxSum=Math.max(currSum,maxSum);
        // }
        // return maxSum;


        int sum=0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            max=Math.max(sum,max);
            if(sum<0){
                sum=0;
            }
        }
        return max;
    }
}