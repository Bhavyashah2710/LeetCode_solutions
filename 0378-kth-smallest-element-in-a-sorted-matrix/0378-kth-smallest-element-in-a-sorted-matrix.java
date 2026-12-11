class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length ;
        int [] vb = new int[n*n] ;
        int id = 0 ;
        for(int i = 0 ; i < n ; i++){
            for(int j = 0  ; j < n ; j++) vb[id++] = matrix[i][j] ;
        }
        Arrays.sort(vb);
        return vb[k-1];
    }
}