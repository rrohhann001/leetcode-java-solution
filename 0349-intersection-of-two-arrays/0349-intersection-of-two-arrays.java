class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        //brute force
        int n=nums1.length;
        int m=nums2.length;
        int k=0;
        int[] temp=new int[n];
        for(int i=0;i<n;i++){
            boolean flag=false;
            for(int j=0;j<m;j++){
                if(nums1[i]==nums2[j]){
                    flag=true;
                    break;
                }
            }
            if(flag){
                boolean duplicate=false;
                for(int r=0;r<k;r++){
                    if(nums1[i]==temp[r]){
                        duplicate=true;
                        break;
                    }
                }
                if(!duplicate){
                    temp[k]=nums1[i];
                    k++;
                }
            }
        }

        //coping elements
        int[] result=new int[k];
        for(int i=0;i<k;i++){
            result[i]=temp[i];
        }
        return result;
    }
}