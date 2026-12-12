class Solution {
    //ye mene khud kiya hai or vo bhi 20 ya 30 min ke ander
    public int maxArea(int[] height) {
        int max=0;
        int i=0;
        int j=height.length-1;
        while(i<j){
            int temp;
            if(height[i]<=height[j]){
                temp=height[i];
                i++;
            }
            else{
                temp=height[j];
                j--;
            }
            temp=temp*((j-i)+1);
            if(max<temp){
                max=temp;
            }
        }
        return max;
        
    }
}