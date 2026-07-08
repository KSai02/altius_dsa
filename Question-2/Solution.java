
class Solution {
    public void rotate(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                matrix[i][j]=matrix[n-j-1][i];
                matrix[n-j-1][i]=matrix[i][j];
                
            }
        }
    }
}
//nums = [4,5,6,7,0,1,2], target = 0
