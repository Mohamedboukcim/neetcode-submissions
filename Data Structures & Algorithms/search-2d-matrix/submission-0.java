class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        int l = 0;
        int r = n-1;


        for(int i=0; i<m; i++){
            if(target>=matrix[i][0] && target<=matrix[i][n-1]){
                while(l<=r){
                    int mid = (l+r)/2;
                    if(target == matrix[i][mid]) return true;
                    else if(target > matrix[i][mid]) l = mid+1;
                    else if(target < matrix[i][mid]) r = mid-1;
                }
            }
        }
        
        return false;
    }
}
