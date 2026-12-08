class Solution {
    public int minimumAverageDifference(int[] nums) {
        long min=Integer.MAX_VALUE;
        int n=nums.length;
int index=0;
long total = 0;

        for (int num : nums) {
            total += num;
        }
         long a=0,b=0;
        for(int i=0;i<nums.length;i++){
           
                a+=nums[i];
                 b=total-a;
               
            
            int left=(int)((a)/(i+1));
            int right=(i==n-1)?0:(int)((b)/(n-i-1));
        
            if(Math.abs((long)(left-right))<min){
                min=Math.abs((long)(left-right));
                index=i;

            }
        }
        return index;
    }
}