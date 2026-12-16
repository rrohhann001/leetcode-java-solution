class Solution {
    public int strStr(String haystack, String needle) {

        //ye dekhna padega ki ye indexOf kese kaam karta hai 
        return haystack.indexOf(needle);





        //second approch copy
        //ye approch same meri first approch jesi hai mujhe lag rha hai tc=m*n
        // int n = haystack.length(), m = needle.length();
        // for (int i = 0; i + m <= n; i++) {
        //     int j = 0;
        //     while (j < m && haystack.charAt(i + j) == needle.charAt(j)) j++;
        //     if (j == m) return i;
        // }
        // return -1;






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
        //     i=result+1;
        // }
        // return -1;
        
    }
}