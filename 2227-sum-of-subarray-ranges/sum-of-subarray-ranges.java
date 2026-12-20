class Solution {
    public long subArrayRanges(int[] nums) {
        long ans=0;
        for(int i=0;i<nums.length;i++){
            int largest=nums[i];
            int smallest=nums[i];
            for(int j=i;j<nums.length;j++){
                if(nums[j]>largest){
                    largest=nums[j];
                }
                if(nums[j]<smallest){
                    smallest=nums[j];
                }
                ans+=(largest-smallest);
            }
            
        }
        return ans;

    }
}