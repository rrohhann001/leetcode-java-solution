class Solution {
    public int[] findErrorNums(int[] nums) {

        //thoda ajeeb hai dobar dekhna padega(mere se nahi hua tha)
        // int dup=0;
        // for(int i=0;i<nums.length;i++){
        //     if(nums[Math.abs(nums[i])-1] <0){
        //         dup=Math.abs(nums[i]);
        //     }
        //     else{
        //         nums[Math.abs(nums[i])-1]*=-1;
        //     }
        // }

        // for(int i=0;i<nums.length;i++){
        //     if(nums[i]>0){
        //         return new int[] {dup,i+1};
        //     }
        // }
        // return null;



        HashMap<Integer,Integer> map=new HashMap<>();
        int duplicate=-1;
        int missing=-1;
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int mis=0;
        for(int i=1;i<=nums.length;i++){
            int freq=map.getOrDefault(i,0);
            if(freq==2){
                duplicate=i;
            }
            if(freq==0){
                missing=i;
            }
        }
        return new int[]{duplicate,missing};
       
    }
}