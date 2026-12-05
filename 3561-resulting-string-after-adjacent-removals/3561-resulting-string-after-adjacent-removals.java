class Solution {
    public String resultingString(String s) {
        StringBuilder result=new StringBuilder();
        Stack<Integer> stack=new Stack<>();
        for(int i=0;i<s.length();i++){
            int temp1=s.charAt(i)-'a';
            if(!stack.isEmpty()){
                int temp2=stack.peek();
                if(temp2+1==temp1 || temp1+1==temp2 || temp2-25==temp1 || temp1-25==temp2){
                    stack.pop();
                    continue;
                }
            }
            stack.push(temp1);
        }

        while(!stack.isEmpty()){
            char ch = (char)('a'+stack.pop());
            result.append(ch);
        }
        return result.reverse().toString();
        
    }
}