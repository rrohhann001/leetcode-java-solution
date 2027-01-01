/** 
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return 	     -1 if num is higher than the picked number
 *			      1 if num is lower than the picked number
 *               otherwise return 0
 * int guess(int num);
 */

public class Solution extends GuessGame {
    //easy tha pure binary search
    public int guessNumber(int n) {
        int lb=1;
        int ub=n;
        while(lb<=ub){
            int mid=lb+(ub-lb)/2;
            int temp=guess(mid);
            if(temp==0){
                return mid;
            }
            else if(temp==-1){
                ub=mid-1;
            }
            else{
                lb=mid+1;
            }
        }
        return -1;
        
    }
}