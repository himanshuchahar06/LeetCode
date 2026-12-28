class Solution {
    public int minLights(int[] lights) {

        int n =lights.length;

        int diff[]= new int [n+1];


             

          
        for(int i=0;i<lights.length;i++){

         if (lights[i]>0){
                int x=Math.max(0,i-lights[i]);
                int y=Math.min(n-1,i+lights[i]);


                diff[x]++;
                diff[y+1]--;






            }
           }

           for(int i=1;i<n;i++){
            diff[i]= diff[i]+diff[i-1];

           }

           // gready step;

           int count=0;
           int i=0;

           while (i<n){
            if(diff[i]>0){
                i++;

            }else{
                count++;
                i=i+3;

            }
           }
         

        
        
        return count ;

    }
}