class Solution {
    //1 approch 
    // void shiftRight(int[] nums,int start){
    //     int j=nums.length-1;
    //     while(j>start){
    //         nums[j]=nums[j-1];
    //         j--;
    //     }
    // }
    public void duplicateZeros(int[] arr) {
        int[] result=new int[arr.length];
        int i=0;
        int j=0;
        while(i<arr.length){
            if(arr[j]==0){
                i++;
            }
            else{
                result[i]=arr[j];
            }
            i++;
            j++;
        }

        //now coping
        for(int k=0;k<arr.length;k++){
            arr[k]=result[k];
        }





        // 1 approch beats 27% and 12 runtime {TC=O(n^2)}
        // int i=0;
        // while(i<arr.length-1){
        //     if(arr[i]==0){
        //         shiftRight(arr,i+1);
        //         arr[i+1]=0;
        //         i++;
        //     }
        //     i++;
        // }
        
    }
}