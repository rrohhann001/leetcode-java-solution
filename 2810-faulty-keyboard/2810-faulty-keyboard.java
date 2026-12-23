class Solution {
    private void reverse(char[] arr,int n){
        int lb=0;
        int ub=n-1;
        while(lb<ub){
            char temp=arr[lb];
            arr[lb]=arr[ub];
            arr[ub]=temp;
            lb++;
            ub--;
        }

    }
    public String finalString(String s) {
        int n=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!='i'){
                n++;
            }
        }
        char[] arr=new char[n];
        int k=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='i'){
                reverse(arr,k);
            }
            else{
                arr[k]=s.charAt(i);
                k++;
            }
        }
        return new String(arr);

    }
}