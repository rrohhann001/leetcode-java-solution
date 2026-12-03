class Solution {
    public boolean isPerfectSquare(int num) {
        if(num==1){
            return true;
        }
        long lb=1;
        long ub=num/2;
        while(lb<=ub){
            long mid=(ub+lb)/2;
            if(mid*mid==num){
                return true;
            }
            else if(mid*mid>num){
                ub=mid-1;
            }
            else{
                lb=mid+1;
            }
        }
        return false;
        
    }
}