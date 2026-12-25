class Solution {
    public int maxProductDifference(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        int one=nums[0]*nums[1];
        int two=nums[n-1]*nums[n-2];
        return two-one;
    }
}