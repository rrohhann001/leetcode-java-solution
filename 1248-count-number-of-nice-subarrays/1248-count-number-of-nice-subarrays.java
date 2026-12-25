//same hai 930 se
class Solution {
    private int numSubarrayWithSumAtMostK(int[] nums, int k) {
        int start=0;
        int count=0;
        int sum=0;
        for(int end=0;end<nums.length;end++){
            //expention 
            sum+=nums[end]%2;

            //shrinking
            while(start<=end && sum>k){
                sum-=nums[start]%2;
                start++;
            }

            count+=(end-start+1);
        }
        return count;
    }
    public int numberOfSubarrays(int[] nums, int k) {
        //ye jyada best hai TC=O(2n), SC=O(1)

        return numSubarrayWithSumAtMostK(nums,k)-numSubarrayWithSumAtMostK(nums,k-1);










        // TC=O(n), SC=O(n)
        //ye copied hai 560 se jyada kuchh samjh mai nahi aaya dobara dekhunga
        // Map<Integer,Integer> map=new HashMap<>();
        // map.put(0,1);
        // int sum=0;
        // int result=0;
        // for(int i=0;i<nums.length;i++){
        //     sum+=nums[i]%2;
        //     if(map.containsKey(sum-k)){
        //         result+=map.get(sum-k);
        //     }
        //     map.put(sum,map.getOrDefault(sum,0)+1);
        // }
        // return result;
    }
}