class Solution {
    public String[] findWords(String[] words) {
        String s1="qwertyuiopQWERTYUIOP";
        String s2="asdfghjklASDFGHJKL";
        String s3="zxcvbnmZXCVBNM";

        int i=0;
        Set<Character> set1=new HashSet<>();
        Set<Character> set2=new HashSet<>();
        Set<Character> set3=new HashSet<>();
        while(i<s1.length()){
            set1.add(s1.charAt(i));

            if(i<s2.length()){
                set2.add(s2.charAt(i));
            }

            if(i<s3.length()){
                set3.add(s3.charAt(i));
            }
            i++;
        }

        List<String> result=new ArrayList<>();
        for(String str:words){
            int j=0;
            if(set1.contains(str.charAt(j))){
                while(j<str.length()){
                    if(!set1.contains(str.charAt(j))){
                        break;
                    }
                    j++;
                }

                if(j==str.length()){
                    result.add(str);
                }
            }
            else if(set2.contains(str.charAt(j))){
                while(j<str.length()){
                    if(!set2.contains(str.charAt(j))){
                        break;
                    }
                    j++;
                }

                if(j==str.length()){
                    result.add(str);
                }
            }
            else{
                while(j<str.length()){
                    if(!set3.contains(str.charAt(j))){
                        break;
                    }
                    j++;
                }

                if(j==str.length()){
                    result.add(str);
                }
            }
        }
        return result.toArray(new String[0]);
        
    }
}