class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            hm.put(nums[i],i);

        }

            
        for(int j=0;j<operations.length;j++){
            int current=operations[j][0];
            int next=operations[j][1];
               int index = hm.remove(current);
            nums[index] = next;
            hm.put(next, index);
            }

        
    return nums;    
    }
}