class Solution {
    public int addDigits(int num) {
        while(num>9){
            int temp=num;
            num=0;
            while(temp>0){
                num+=temp%10;
                temp=temp/10;
            }

        }
        return num;
        
    }
}