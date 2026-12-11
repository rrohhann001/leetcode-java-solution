class Solution {
    public int maximumProduct(int[] nums) {
        int max1=Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;
        int max3=Integer.MIN_VALUE;

        int min1=Integer.MAX_VALUE;
        int min2=Integer.MAX_VALUE;

        for(int i=0;i<nums.length;i++){
            if(max1<nums[i]){
                max3=max2;
                max2=max1;
                max1=nums[i];
            }
            else if(max2<nums[i]){
                max3=max2;
                max2=nums[i];
            }
            else if(max3<nums[i]){
                max3=nums[i];
            }

            //minimum ke liye
            if(min1>nums[i]){
                min2=min1;
                min1=nums[i];
            }
            else if(min2>nums[i]){
                min2=nums[i];
            }
        }

        int product1=min1*min2*max1;
        int product2=max1*max2*max3;

        return Math.max(product1,product2);








        //T.C=O(nlogn)
        //meri first approch solve karte karte solve ki masst hai ek baar or dekhna h
        // if(nums.length==3){
        //     return nums[0]*nums[1]*nums[2];
        // }
        // Arrays.sort(nums);
        // int n=nums.length-1;
        // if(nums[n]<0 || (nums[0]*nums[1])<(nums[n-1]*nums[n-2])){
        //     return nums[n]*nums[n-1]*nums[n-2];
        // }
        // return nums[0]*nums[1]*nums[n];

    }
}