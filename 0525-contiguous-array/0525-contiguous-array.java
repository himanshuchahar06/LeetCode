class Solution {
    public int findMaxLength(int[] nums) {
      
   

    
        for (int  i=0;i<nums.length;i++){

            if(nums[i]==0){
                nums[i]=-1;

            }else{
                nums[i]=+1;

            }

        }

        int pre[]= new int [nums.length];
        pre[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            pre[i]= pre[i-1]+nums[i];

        }

        int max=0;


    HashMap<Integer,Integer>map= new HashMap<>();
    map.put(0,-1);
   
    for (int i=0;i<pre.length;i++){
        if(map.containsKey(pre[i])){
            max=Math.max(max,i-map.get(pre[i]));
            
        }else{
            map.put(pre[i],i);

        }
    }

    return max;
        
    }
}