class Solution {
    public String removeDigit(String number, char digit) {
        int[] freq=new int[number.length()];
        int k=0;
        int n=number.length();
        for(int i=0;i<n;i++){
            if(digit==number.charAt(i)){
                freq[k]=i;
                k++;
            }
        }

        if(k==1){
            return number.substring(0,freq[0])+number.substring(freq[0]+1);
        }
        int i=0;
        while(i<k && freq[i]+1<n){
            if(number.charAt(freq[i]+1) >digit){
                return number.substring(0,freq[i])+number.substring(freq[i]+1);
            }
            i++;
        }
        if(i<k && freq[i]+1==n){
            return number.substring(0,freq[i]);
        }
        return number.substring(0,freq[i-1])+number.substring(freq[i-1]+1);
        
    }
}