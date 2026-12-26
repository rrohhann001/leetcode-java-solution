class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        //second approch copied hai TC=O(n) SC=O(1)
        boolean[] arr=new boolean[101];
        for(int num:bulbs){
            arr[num]=!arr[num]; //number vale index par (false) ko true kare ke store
        }

        // ye ab sort mai hi store hoga
        List<Integer> result=new ArrayList<>();
        for(int i=1;i<arr.length;i++){
            if(arr[i]){
                result.add(i);
            }
        }
        return result;









        //approch 1 first optimize
        // Set<Integer> set=new HashSet<>();
        // for(int num:bulbs){
        //     if(!set.add(num)){  // already on -> turn it off
        //         set.remove(num);
        //     }
        // }

        // List<Integer> result=new ArrayList<>(set);
        // Collections.sort(result);
        // return result;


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