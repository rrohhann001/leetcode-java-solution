class Solution {
    public int maximumProduct(int[] nums) {








        //T.C=O(nlogn)
        //meri first approch solve karte karte solve ki masst hai ek baar or dekhna h
        if(nums.length==3){
            return nums[0]*nums[1]*nums[2];
        }
        Arrays.sort(nums);
        int n=nums.length-1;
        if(nums[n]<0 || (nums[0]*nums[1])<(nums[n-1]*nums[n-2])){
            return nums[n]*nums[n-1]*nums[n-2];
        }
        return nums[0]*nums[1]*nums[n];

        
        



        
    }
}