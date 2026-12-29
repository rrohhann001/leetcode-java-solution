class Solution {
    public int countDistinct(int[] nums, int k, int p) {
        Set<List<Integer>> set = new HashSet<>();
        int temp[]=new int[nums.length];
        int count=0;
        for(int i=0;i<nums.length;i++){
            List<Integer> subarray = new ArrayList<>();
            int divis=0;
            for(int j=i;j<nums.length;j++){
                if(nums[j]%p==0){
                    divis++;
                }
                if(divis>k){
                    break;
                }
                subarray.add(nums[j]);
                if(set.add(new ArrayList<>(subarray))){
                    count++;
                }
                
            }
        }
        return count;
        

    }
}