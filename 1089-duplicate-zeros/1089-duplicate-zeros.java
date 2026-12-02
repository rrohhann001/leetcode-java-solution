class Solution {
    void shiftRight(int[] nums,int start){
        int j=nums.length-1;
        while(j>start){
            nums[j]=nums[j-1];
            j--;
        }
    }
    public void duplicateZeros(int[] arr) {
        int i=0;
        while(i<arr.length-1){
            if(arr[i]==0){
                shiftRight(arr,i+1);
                arr[i+1]=0;
                i++;
            }
            i++;
        }
        
    }
}