class Solution {
    public int mySqrt(int x) {
        for(long i = 0; i< x/2 +2; i++){
            if(i * i == x){
                return (int)i;
            }
            else if(i*i < x && (i+1) * (i+1) > x){
                return (int)i;
            }
        }return -1;
    }
}