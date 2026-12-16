class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int[] result=new int[2*n];
        int j=n;
        for(int i=0;i<n && j<2*n;i++,j++){
            result[i]=nums[i];
            result[j]=nums[i];
        }
        return result;
        
    }
}