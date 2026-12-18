class Solution {
    public int subarraySum(int[] nums, int k) {
        //optimize yedekhna padega dhang se optimize karne ke liye
        Map<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        int sum=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            if(map.containsKey(sum-k)){
                count+=map.get(sum-k);
            }
            map.put(sum,map.getOrDefault(sum,0)+1);
            
        }
        return count;








        //brute force
        // int count=0;
        // int n=nums.length;
        // for(int i=0;i<n;i++){
        //     int temp=0;
        //     for(int j=i;j<n;j++){
        //         temp+=nums[j];
        //         if(temp==k){
        //             count++;
        //         }
        //     }
        // }
        // return count;
        
    }
}