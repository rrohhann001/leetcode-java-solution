class Solution {
    public int[] sortArrayByParity(int[] nums) {
        //hum aise bhi kar sakte hai (dekha tha kisi or ka)
        int j=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0){
                int temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
                j++;
            }
        }
        return nums;


        //meri first approch tha beast 83.29& and 1ms runtime {TC=O(n), SC=O(n)}
        // int n=nums.length;
        // int[] result=new int[n];
        // int k=0;
        // int j=n-1;
        // for(int i=0;i<n;i++){
        //     if(nums[i]%2==0){
        //         result[k]=nums[i];
        //         k++;
        //     }
        //     else{
        //         result[j]=nums[i];
        //         j--;
        //     }
        // }
        // return result;
        
    }
}