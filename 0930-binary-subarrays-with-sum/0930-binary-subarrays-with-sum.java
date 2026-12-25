//same as 1248
class Solution {
    public int numSubarraysWithSumAtMostK(int[] nums, int goal) {
        int start=0;
        int sum=0;
        int count=0;
        for(int end=0;end<nums.length;end++){
            sum+=nums[end];

            while(start<=end && sum>goal){
                sum-=nums[start];
                start++;
            }

            count+=(end-start+1);
        }
        return count;
    }
    public int numSubarraysWithSum(int[] nums, int goal) {

        //TC=O(2n), SC=O(1)
        return numSubarraysWithSumAtMostK(nums,goal)-numSubarraysWithSumAtMostK(nums,goal-1);








        //TC=O(n), SC=O(n)
        //ye approch hai to sahi lekin samjh mai nahi aayi 
        //copy hai 560 se jara bhi samjh mai nahi aayi
        // HashMap<Integer,Integer> map=new HashMap<>();
        // map.put(0,1);
        // int count=0;
        // int sum=0;
        // for(int i=0;i<nums.length;i++){
        //     sum+=nums[i];
        //     if(map.containsKey(sum-goal)){
        //         count+=map.get(sum-goal);
        //     }
        //     map.put(sum,map.getOrDefault(sum,0)+1);
        // }
        // return count;
    }
}