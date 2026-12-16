class Solution {
    public int strStr(String haystack, String needle) {

        return haystack.indexOf(needle);






        //meri first approch TC=m*n 
        // int i=0;  
        // while(i<haystack.length()){
        //     int j=0;
        //     int result=i;
        //     while(j<needle.length() && i<haystack.length()){
        //         if(needle.charAt(j)!=haystack.charAt(i)){
        //             break;
        //         }
        //         i++;
        //         j++;
        //     }
        //     if(j==needle.length()){
        //         return result;
        //     }
        //     if(result==i){
        //         i++;
        //     }
        //     else{
        //         i=result+1;
        //     }
        // }
        // return -1;
        
    }
}