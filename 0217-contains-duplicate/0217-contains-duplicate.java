class Solution {
    public boolean containsDuplicate(int[] nums) {
        //optimized
        Set<Integer> set=new HashSet<>();
        // HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(set.contains(nums[i])){
            // if(map.containsKey(nums[i])){
                return true;
            }
            set.add(nums[i]);
            // map.put(nums[i],1);
        }
        return false;




        //brute force
        //time limit exceeded
        // int n=nums.length;
        // for(int i=0;i<n;i++){
        //     for(int j=i+1;j<n;j++){
        //         if(nums[i]==nums[j]){
        //             return true;
        //         }
        //     }
        // }
        // return false;
        
    }
}