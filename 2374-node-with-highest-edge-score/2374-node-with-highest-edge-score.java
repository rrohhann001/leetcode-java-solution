class Solution {
    public int edgeScore(int[] edges) {
        //ye quetion bohut badhiya hai dobara dekhna padega
        long[] map=new long[edges.length];
        for(int i=0;i<edges.length;i++){
            map[edges[i]]=map[edges[i]]+i;
        }
        long max=0l;
        int ans=0;
        for(int i=0;i<map.length;i++){
            if(map[i]>max){
                max=map[i];
                ans=i;
            }
        }
        return ans;
        
    }
}