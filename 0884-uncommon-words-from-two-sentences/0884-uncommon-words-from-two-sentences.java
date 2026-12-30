class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        String[] arr1=s1.split("\\s");
        String[] arr2=s2.split("\\s");

        List<String> result=new ArrayList<>();
        Map<String,Integer> map=new HashMap<>();
        
        for(String str:arr1){
            map.put(str,map.getOrDefault(str,0)+1);
        }

        for(String str:arr2){
            map.put(str,map.getOrDefault(str,0)+1);
        }

        for(int i=0;i<arr1.length || i<arr2.length;i++){
            if(i<arr1.length && map.get(arr1[i])==1){
                result.add(arr1[i]);
            }
            if(i<arr2.length && map.get(arr2[i])==1){
                result.add(arr2[i]);
            }
        }

        // String[] ans=new String[result.size()];
        // for(int i=0;i<result.size();i++){
        //     ans[i]=result.get(i);
        // }
        // return ans;

        return result.toArray(new String[result.size()]);


        
    }
}