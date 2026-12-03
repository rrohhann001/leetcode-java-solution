class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row=0;
        int cols=matrix[0].length-1;
        while(row < matrix.length && cols>=0){
            if(matrix[row][cols]==target){
                return true;
            }
            else if(matrix[row][cols]>target){
                cols--;
            }
            else{
                row++;
            }
        }
        return false;



        //this is my first approch by binary search{ TC=O(n), SC=O(1)}
        //beats 33.13% and 4ms runtime
        // int row=matrix.length;     
        // int i=0;
        // while(i<row){
        //     int colsLB=0;
        //     int colsUB=matrix[i].length-1;
        //     while(colsLB<=colsUB){
        //         int mid=(colsUB+colsLB)/2;
        //         if(matrix[i][mid]==target){
        //             return true;
        //         }
        //         else if(matrix[i][mid]>target){
        //             colsUB=mid-1;
        //         }
        //         else{
        //             colsLB=mid+1;
        //         }
        //     }
        //     i++;
        // }
        // return false;
    }
}