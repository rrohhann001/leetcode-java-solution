class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int sum=0;
        int i=0;
        while(i<k){
            sum+=arr[i];
            i++;
        }
        int count=0;
        if(sum/k>=threshold){
            count++;
        }
        while(i<arr.length){
            sum=sum+arr[i];
            sum=sum-arr[i-k];
            if(sum/k>=threshold){
                count++;
            }
            i++;
        }
        return count;
        
    }
}