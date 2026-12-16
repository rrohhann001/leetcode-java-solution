class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] result=new int[nums.length];
        int k=0;
        int j=n;
        for(int i=0;i<n && j<2*n;i++,j++){
            result[k]=nums[i];
            k++;
            result[k]=nums[j];
            k++;
        }
        return result;
        
    }
}