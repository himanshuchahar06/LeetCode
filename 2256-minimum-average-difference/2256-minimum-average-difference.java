class Solution {
    public int minimumAverageDifference(int[] nums) {
            int n = nums.length;
        long pre[]= new  long[nums.length];
        pre[0]=nums[0];
        for (int i=1;i<nums.length;i++){

            pre[i]=nums[i]+pre[i-1];
        }
        long min=Long.MAX_VALUE;
        int index=-1;


       for(int i=0;i<pre.length;i++){

        long s=pre[i]/(i+1);
        long r=0;
        if(i!=n-1){
        r=(pre[n-1]-pre[i])/(n-i-1);
        }

       long res = Math.abs(s-r);


        if(res<min){
            min=res;
            index=i;
           

        }






            
         }


       
       return index;
    }
}