class Solution {
    public int bulbSwitch(int n) {
        return (int)Math.sqrt(n);





        //ye bhi brute force hai {TC=O(n), SC=O(n)}
        // int count=0;
        // int i=1;
        // while(i<=n){
        //     int temp=(int)Math.sqrt(i);
        //     if(temp*temp==i){
        //         count++;
        //     }
        //     i++;
        // }
        // return count;





        //brute force and memory limit exceeded
        // int i=1;
        // int k=1;
        // int[] arr=new int[n+1];
        // while(k<=n){
        //     while(i<=n){
        //         arr[i]=arr[i]^1;
        //         i=i+k;
        //     }
        //     k++;
        //     i=k;
        // }

        // int count=0;
        // for(int j=1;j<n+1;j++){
        //     if(arr[j]!=0){
        //         count++;
        //     }
        // }
        // return count;
        
    }
}