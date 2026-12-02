class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int n=nums.length;
        int[] result=new int[n];
        int k=0;
        int j=n-1;
        for(int i=0;i<n;i++){
            if(nums[i]%2==0){
                result[k]=nums[i];
                k++;
            }
            else{
                result[j]=nums[i];
                j--;
            }
        }
        return result;
        
    }
}