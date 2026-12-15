class Solution {
    public int[] getAverages(int[] nums, int k) {
        int[] result=new int[nums.length];
        Arrays.fill(result,-1);
        int d=k*2+1;
        long sum=0;

        if(d>nums.length){
            return result;
        }
        for(int i=0;i<d;i++){
            sum+=nums[i];
        }

        int j=0;
        int i=d;
        result[k]=(int)(sum/d);
        k++;
        while(i<nums.length){
            sum-=nums[j];
            sum+=nums[i];
            //mujhe ish mai sab se jyada ish type casting mai hui thi
            result[k]=(int)(sum/d);
            i++;
            j++;
            k++;
        }
        
        return result;
    }
}