class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row=matrix.length;
        
        int rowLB=0;
        
        int i=0;
        while(i<row){
            int colsLB=0;
            int colsUB=matrix[i].length-1;
            while(colsLB<=colsUB){
                int mid=(colsUB+colsLB)/2;
                if(matrix[i][mid]==target){
                    return true;
                }
                else if(matrix[i][mid]>target){
                    colsUB=mid-1;
                }
                else{
                    colsLB=mid+1;
                }
            }
            i++;
        }
        return false;
    }
}