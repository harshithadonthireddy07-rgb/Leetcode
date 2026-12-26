class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans=new ArrayList<>();
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int num:bulbs){
hm.put(num,hm.getOrDefault(num,0)+1);
        }
        for(int num:bulbs){
            if(hm.get(num)%2!=0 && !ans.contains(num)){
                ans.add(num);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}