class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length ;
        int firstsum = 0 ;
        for ( int i = 0 ; i < k ; i++) firstsum += nums[i];
        int maxsum = firstsum ;
        for(int i = k ; i < n ; i++){
            firstsum = firstsum - nums[i-k] + nums[i] ;
            if(firstsum > maxsum) maxsum = firstsum ;
        }
        return (double) maxsum/k;
    }
}