class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int lb=0;
        int ub=letters.length-1;
        char ans=letters[0];
        while(lb<=ub){
            int mid=lb+(ub-lb)/2;
            if(letters[mid]>target){
                ans=letters[mid];
                ub=mid-1;
            }
            else{
                lb=mid+1;
            }
        }
        return ans;
    }
}