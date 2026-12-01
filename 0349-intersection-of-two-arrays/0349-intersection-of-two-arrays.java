class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        //optimized
        Set<Integer> set1=new HashSet<>();
        Set<Integer> set2=new HashSet<>();
        for(int num:nums1){
            set1.add(num);
        }

        for(int i=0;i<nums2.length;i++){
            if(set1.contains(nums2[i])){
                set2.add(nums2[i]);
            }
        }

        int[] result=new int[set2.size()];
        int i=0;
        //ye new cheez hai
        // Iterator<Integer> it=set2.iterator();
        // while(it.hasNext()){
        //     result[i]=it.next();
        //     i++;
        // }
        for (int num : set2) {
            result[i++] = num;
        }
        return result;








        //brute force
        // int n=nums1.length;
        // int m=nums2.length;
        // int k=0;
        // int[] temp=new int[n];
        // for(int i=0;i<n;i++){
        //     boolean flag=false;
        //     for(int j=0;j<m;j++){
        //         if(nums1[i]==nums2[j]){
        //             flag=true;
        //             break;
        //         }
        //     }
        //     if(flag){
        //         boolean duplicate=false;
        //         for(int r=0;r<k;r++){
        //             if(nums1[i]==temp[r]){
        //                 duplicate=true;
        //                 break;
        //             }
        //         }
        //         if(!duplicate){
        //             temp[k]=nums1[i];
        //             k++;
        //         }
        //     }
        // }

        // //coping elements
        // int[] result=new int[k];
        // for(int i=0;i<k;i++){
        //     result[i]=temp[i];
        // }
        // return result;
    }
}