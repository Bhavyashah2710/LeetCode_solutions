class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int min = 0 ;
        int max =  0 ;
        for(int w : weights){
            min = Math.max( min , w );
            max += w ;
        }
        while(min<=max){
            int mid = min + (max-min)/2 ;
            if(fun(weights,days,mid)) max = mid-1 ;
            else min = mid + 1 ;
        }
        return min ;      
    }
    public boolean fun(int[] weights , int days , int capa){
        int b = 1 ;
        int v = 0 ;
        for(int w : weights){
            if( v + w <= capa)    v+=w;
            else {
                b++;
                v = w;
            }
        }
        return b <= days;
    }
}