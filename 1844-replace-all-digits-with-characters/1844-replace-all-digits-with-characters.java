class Solution {
    public String replaceDigits(String s) {
        char[] arr=s.toCharArray();
        for(int i=1;i<arr.length;i+=2){
            arr[i]=(char)(arr[i-1]+(arr[i]-'0'));
        }
        return new String(arr);


        //my first approch beats 53.93 TC=O(n), SC=O(1)
        // StringBuilder result=new StringBuilder();
        // int i=0;
        // int j=1;
        // int n=s.length();
        // while(i<n){
        //     result.append(s.charAt(i));
        //     if(j<n){
        //         char ch=(char)(s.charAt(i)+(s.charAt(j)-'0'));
        //         result.append(ch);
        //     }
        //     i+=2;
        //     j+=2;
        // }
        // return result.toString();
        
    }
}