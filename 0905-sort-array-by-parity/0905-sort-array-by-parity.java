class Solution {
    public int[] sortArrayByParity(int[] nums) {
        //hum aise bhi kar sakte hai (dekha tha kisi or ka)(easy hi tha)
        // int j=0;
        // for(int i=0;i<nums.length;i++){
        //     if(nums[i]%2==0){
        //         int temp=nums[i];
        //         nums[i]=nums[j];
        //         nums[j]=temp;
        //         j++;
        //     }
        // }
        // return nums;

        //sir ki approch college mai(ye jyada best hai kyoki ish mai TC= O(n/2))
        int lb=0;
        int ub=nums.length-1;
        while(lb<ub){
            if(nums[lb]%2==0){
                lb++;
            }
            else if(nums[ub]%2!=0){
                ub--;
            }
            else{
                int temp=nums[lb];
                nums[lb]=nums[ub];
                nums[ub]=temp;
                lb++;
                ub--;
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