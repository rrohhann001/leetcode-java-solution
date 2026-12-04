class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        Set<Integer> set=new HashSet<>();
        ArrayList<Integer> list=new ArrayList<>(map.values());
        for(int i=0;i<list.size();i++){
            int freq=list.get(i);
            if(set.contains(freq)){
                return false;
            }
            set.add(freq);
        }
        return true;
        
    }
}