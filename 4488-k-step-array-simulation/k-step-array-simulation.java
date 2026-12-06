class Solution {
    public int[] simulateArray(int[] nums, int k) {
        if (nums.length == 0) return nums;
        int[] updated=new int[nums.length];
           for(int i=0;i<nums.length;i++){
            updated[i]=nums[i];
        }
        for(int j=0;j<k;j++){

        for(int i=0;i<nums.length;i++){
            
            
            if(i<nums.length-1 && nums[i]<=nums[i+1]){
                updated[i]--;
            }
            if(i>0 && nums[i]>nums[i-1]){
                updated[i]++;
            }
        }
        for(int i=0;i<nums.length;i++){
            nums[i]=updated[i];
        }
        }
    return updated;    
    }
}