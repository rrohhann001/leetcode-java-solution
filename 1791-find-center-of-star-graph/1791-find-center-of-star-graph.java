class Solution {
    public int findCenter(int[][] edges) {
        int center1=edges[0][0];
        int center2=edges[0][1];
        int count1=0;
        int count2=0;

        for(int i=1;i<edges.length;i++){
            for(int j=0;j<edges[0].length;j++){
                if(center1==edges[i][j]){
                    count1++;
                }
                else if(center2==edges[i][j]){
                    count2++;
                }
            }
        }

        if(count1>count2){
            return center1;
        }

        return center2;
        
    }
}