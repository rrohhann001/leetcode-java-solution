class Solution {
    public String replaceDigits(String s) {
        StringBuilder result=new StringBuilder();
        int i=0;
        int j=1;
        int n=s.length();
        while(i<n){
            result.append(s.charAt(i));
            if(j<n){
                char ch=(char)(s.charAt(i)+(s.charAt(j)-'0'));
                result.append(ch);
            }
            i+=2;
            j+=2;
        }
        return result.toString();
        
    }
}