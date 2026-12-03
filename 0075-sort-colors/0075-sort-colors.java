class Solution {
    public void sortColors(int[] nums) {
        int[] temp=new int[3];
        for(int i=0;i<nums.length;i++){
            temp[nums[i]]++;
        }
        int i=0;
        int j=0;
        while(i<3){
            int k=temp[i];
            while(k>0){
                nums[j]=i;
                j++;
                k--;
            }
            i++;
        }
        
        
    }
}