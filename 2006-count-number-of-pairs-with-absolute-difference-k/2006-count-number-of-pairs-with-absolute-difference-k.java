class Solution {
    public int countKDifference(int[] nums, int k) {
        //ye optimize karna hai
        //ye meri approch nahi hai thodi bohut samajh mai aayi hai dobara dekhna hai
        int[] arr=new int[101];
        for(int i=0;i<nums.length;i++){
            arr[nums[i]]++;
        }

        int ans=0;
        for(int i=k+1;i<101;i++){
            ans+=arr[i]*arr[i-k];
        }
        return ans;




        //using hashmap(ye bhi mera nahi tha)
        // HashMap<Integer,Integer> map=new HashMap<>();
        // int ans=0;
        // for(int num:nums){
        //     int t1=num-k;
        //     int t2=num+k;

        //     if(map.containsKey(t1)){
        //         ans+=map.get(t1);
        //     }

        //     if(map.containsKey(t2)){
        //         ans+=map.get(t2);
        //     }

        //     if(map.containsKey(num)){
        //         map.put(num,map.get(num)+1);
        //     }
        //     else{
        //         map.put(num,1);
        //     }
        // }
        // return ans;





        //brute force
        // int count=0;
        // int n=nums.length;
        // for(int i=0;i<n;i++){
        //     for(int j=i+1;j<n;j++){
        //         if(Math.abs(nums[i]-nums[j])==k){
        //             count++;
        //         }
        //     }
        // }
        // return count;
    }
}