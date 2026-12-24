class Solution {
    public boolean isPowerOfTwo(int n) {
        int i=0;
        for(i=0;i<=31;i++){
            if(Math.pow(2,i)==n){
                return true;
            }
           
        }
        return false;
    }
}