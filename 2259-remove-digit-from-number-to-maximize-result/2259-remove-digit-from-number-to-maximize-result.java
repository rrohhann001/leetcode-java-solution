class Solution {
    public String removeDigit(String number, char digit) {
        int[] freq=new int[number.length()];
        int digt=digit-'0';
        int k=0;
        for(int i=0;i<number.length();i++){
            int temp=number.charAt(i)-'0';
            if(digt==temp){
                freq[k]=i;
                k++;
            }
        }

        if(k==1){
            return number.substring(0,freq[0])+number.substring(freq[0]+1);
        }
        int i=0;
        while(i<k && freq[i]+1<number.length()){
            if(number.charAt(freq[i]+1) >digit){
                return number.substring(0,freq[i])+number.substring(freq[i]+1);
            }
            i++;
        }
        if(i<k && freq[i]+1==number.length()){
            return number.substring(0,freq[i]);
        }
        return number.substring(0,freq[i-1])+number.substring(freq[i-1]+1);
        
    }
}