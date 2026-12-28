class Solution {
    public int addDigits(int num) {
        if(num==0){
            return 0;
        }
        if(num%9==0){
            return 9;
        }
        return num%9;





        //meri first approch
        //mene khud kiya easy tha
        // while(num>9){
        //     int temp=num;
        //     num=0;
        //     while(temp>0){
        //         num+=temp%10;
        //         temp=temp/10;
        //     }

        // }
        // return num;
        
    }
}