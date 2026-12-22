class Solution {
    public String reverseWords(String s) {
        String[] words=s.split("\\s");
        StringBuilder result=new StringBuilder();
        for(int i=0;i<words.length;i++){
            int j=words[i].length()-1;
            while(j>=0){
                result.append(words[i].charAt(j));
                j--;
            }
            if(i<words.length-1){
                result.append(" ");
            }
        }
        return result.toString();
        
    }
}