class Solution {
    public String reverseWords(String s) {
        char[] arr=s.toCharArray();
        int start=0;
        int end=0;
        while(end<arr.length){
            while(end<arr.length && arr[end]!=' '){
                end++;
            }
            int i=start;
            int j=end-1;
            while(i<j){
                char temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                j--;
                i++;
            }
            end++;
            start=end;
        }
        return new String(arr);
        








        //this is my first approch TC=O(numbers of character) SC=O(number of words)
        // String[] words=s.split("\\s");
        // StringBuilder result=new StringBuilder();
        // for(int i=0;i<words.length;i++){
        //     int j=words[i].length()-1;
        //     while(j>=0){
        //         result.append(words[i].charAt(j));
        //         j--;
        //     }
        //     if(i<words.length-1){
        //         result.append(" ");
        //     }
        // }
        // return result.toString();
        
    }
}