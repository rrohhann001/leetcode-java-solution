class Solution {
    public String resultingString(String s) {
        //kisi or ka dekha tha lekin same meri approchjesi hai ishi vajha se samjh aga
        StringBuilder result=new StringBuilder();
        for(char ch:s.toCharArray()){
            int top=result.length()-1;
            if(top>=0){
                //ye same hi hai commented vale jesa but without stack
                int diff=Math.abs(ch-result.charAt(top));
                if(diff==1 || diff==25){
                    result.deleteCharAt(top);//in build method yad nahi sahi se
                    continue;
                }
            }
            result.append(ch);
        }
        return result.toString();






        //mene khud se kya hai bas thoda bohut syntax ki dikkat thi dobara dekh saktah
        // StringBuilder result=new StringBuilder();
        // Stack<Integer> stack=new Stack<>();
        // for(int i=0;i<s.length();i++){
        //     int temp1=s.charAt(i)-'a';
        //     if(!stack.isEmpty()){
        //         int temp2=stack.peek();
        //         if(temp2+1==temp1 || temp1+1==temp2 || temp2-25==temp1 || temp1-25==temp2){
        //             stack.pop();
        //             continue;
        //         }
        //     }
        //     stack.push(temp1);
        // }

        // while(!stack.isEmpty()){
        //     char ch = (char)('a'+stack.pop());
        //     result.append(ch);
        // }
        // return result.reverse().toString();
        
    }
}