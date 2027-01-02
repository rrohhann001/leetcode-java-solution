class Solution {
    //youtube approch dobara dekhna padega 
    List<List<Integer>> result=new ArrayList<>();
    private void findSubsets(int[] nums, int index, List<Integer> sublist){
        //base case
        if(index==nums.length){
            result.add(new ArrayList<>(sublist));
            return;
        }

        //pick
        sublist.add(nums[index]);
        findSubsets(nums,index+1,sublist);

        //while backtracking, we need to remove the last added element
        sublist.remove(sublist.size()-1); //example size=4 so index=3rd
        //no pick
        findSubsets(nums,index+1,sublist);
        // since we have not added any element so, no need
        //to remove anything while backtracking



    }
     
    public List<List<Integer>> subsets(int[] nums) {
        findSubsets(nums,0,new ArrayList<>());
        return result;







        //ye thoda thoda dekh kar kiya hai to ye dobara dekhna padega
        // fisrt approch samjh mai nahi aayi
        // int n=1<<nums.length;
        // for(int i=0;i<n;i++){
        //     List<Integer> ans=new ArrayList<>();
        //     for(int j=0;j<nums.length;j++){
        //         if((i&(1<<j))!=0){
        //             ans.add(nums[j]);
        //         }
        //     }
        //     result.add(ans);
        // }
        // return result;
        
    }
}