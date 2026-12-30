class Solution {
    public int countWords(String[] words1, String[] words2) {
        //by using only one hashMap
        Map<String,Integer> map=new HashMap<>();
        int count=0;
        for(String str:words1){
            map.put(str,map.getOrDefault(str,0)+1);
        }

        for(String str:words2){
            if(map.containsKey(str) && map.get(str)<=1){
                map.put(str,map.getOrDefault(str,0)-1);
            }
        }

        for(String str:words1){
            if(map.get(str)==0){
                count++;
            }
        }
        return count;
        //easy hi tha ye bhi
        // Map<String,Integer> map1=new HashMap<>();
        // Map<String,Integer> map2=new HashMap<>();
        // int count=0;
        // int n=words1.length;
        // int m=words2.length;
        // for(int i=0;i<n || i<m;i++){
        //     if(i<n){
        //         map1.put(words1[i],map1.getOrDefault(words1[i],0)+1);
        //     }
        //     if(i<m){
        //         map2.put(words2[i],map2.getOrDefault(words2[i],0)+1);
        //     }
        // }

        // for(String str:words2){
        //     if(map1.containsKey(str) && map1.get(str)==1 && map2.get(str)==1){
        //         count++;
        //     }
        // }
        // return count;

    
        
    }
}