class Solution {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        int n=nums1.length;
        int m=nums2.length;
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<n;i++){
            hm.put(nums1[i][0],nums1[i][1]);
        }
        for(int i=0;i<m;i++){
            if(hm.containsKey(nums2[i][0])){
                hm.put(nums2[i][0],hm.get(nums2[i][0])+nums2[i][1]);
            }
            else{
               hm.put(nums2[i][0],nums2[i][1]);  
            }
        }
     int[][] result=new int[hm.size()][2];
     int i=0;
     for (Map.Entry<Integer, Integer> entry : hm.entrySet()) {
    result[i][0] = entry.getKey();
    result[i][1] = entry.getValue();
    i++;
}
Arrays.sort(result, (a, b) -> Integer.compare(a[0], b[0]));
return result;
    }
}