class Solution {
    public boolean canAliceWin(int n) {
        int turn=0;
        int remove=10;
        while(n>=remove){
            n-=remove;
            remove-=1;
            turn=1-turn;
        }
        
        return turn==1;
    }
}