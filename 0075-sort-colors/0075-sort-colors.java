class Solution {
    private void swap(int[] nums, int i, int j){
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }

    public void sortColors(int[] nums) {
        int low=0;
        int mid=0;
        int high=nums.length-1;
        while(mid<=high){
            if(nums[mid]==0){
                swap(nums,low,mid);
                low++;
                mid++;
            }
            else if(nums[mid]==1){
                mid++;
            }
            else{
                swap(nums,mid,high);
                high--;
            }

        }




        //meri 1 approch 100% beats. TC=O(2n)=O(n), SC=O(1) easy hi tha
        // int[] temp=new int[3];
        // for(int i=0;i<nums.length;i++){
        //     temp[nums[i]]++;
        // }
        // int i=0;
        // int j=0;
        // while(i<3){
        //     int k=temp[i];
        //     while(k>0){
        //         nums[j]=i;
        //         j++;
        //         k--;
        //     }
        //     i++;
        // }
        
        
    }
}