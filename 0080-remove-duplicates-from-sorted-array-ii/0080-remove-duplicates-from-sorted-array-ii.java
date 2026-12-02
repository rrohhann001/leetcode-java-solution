class Solution {
    public int removeDuplicates(int[] nums) {
        int j=0;
        int k=1;
        int i=1;
        for(;i<nums.length;i++){
            if(nums[j]!=nums[i]){
                if(k>=2){
                    j++;
                    nums[j]=nums[i-1];
                    k=1;
                }
                j++;
                nums[j]=nums[i];
            }
            else{
                k++;
            }
        }
        if(k>=2){
            j++;
            nums[j]=nums[i-1];
        }
        return j+1;
        
    }
}