class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        Arrays.sort(tokens);
        int i=0;
        int j=tokens.length-1;
        int score=0;
        while(i<=j){
            if(score>=1 && power<tokens[i]){
                power=power+tokens[j];
                j--;
                score--;
            }
            power=power-tokens[i];
            i++;
            if(power>=0){
                score++;
            }
        }
        return score;
    }
}