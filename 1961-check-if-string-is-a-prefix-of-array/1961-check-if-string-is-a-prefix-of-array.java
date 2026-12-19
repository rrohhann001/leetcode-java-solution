class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder s2=new StringBuilder();
        int n=s.length();
        for(int i=0;i<words.length;i++){
            if(s2.length()>=n){
                break;
            }
            int j=0;
            while(j<words[i].length()){
                s2.append(words[i].charAt(j));
                j++;

            }
        }

        return s.equals(s2.toString());
    }
}