class Solution {
    public double minimumAverage(int[] nums) {
        Arrays.sort(nums);
        double[] averages=new double[nums.length/2];
        for(int i=0;i<nums.length/2;i++){
            averages[i]=(nums[i]+nums[nums.length-i-1])/2.0;
        }
        double min=Integer.MAX_VALUE;
        for(int i=0;i<averages.length;i++){
            if(averages[i]<min){
                min=averages[i];
            }
        }
        return min;
    }
}