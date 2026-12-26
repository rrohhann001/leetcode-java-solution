class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        //approch first optimize
        Set<Integer> set=new HashSet<>();
        for(int num:bulbs){
            if(!set.add(num)){
                set.remove(num);
            }
        }

        List<Integer> result=new ArrayList<>(set);
        Collections.sort(result);
        return result;


        //meri first approch ishi ko optimeze karta hun
        // Map<Integer,Integer> map=new HashMap<>();
        // for(int i=0;i<bulbs.size();i++){
        //     map.put(bulbs.get(i),map.getOrDefault(bulbs.get(i),0)+1);
        // }

        // List<Integer> result=new ArrayList<>();
        // Set<Integer> set=new HashSet<>();
        // for(int i=0;i<bulbs.size();i++){
        //     if(map.get(bulbs.get(i))%2!=0 && set.add(bulbs.get(i))){
        //         result.add(bulbs.get(i));
        //     }
        // }
        // Collections.sort(result);
        // return result;
        
    }
}