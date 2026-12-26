class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        int srow = 0, erow = matrix.length - 1, scol = 0, ecol = matrix[0].length - 1;
        while(srow <= erow && scol <= ecol){
            for(int j=scol ; j<= ecol ; j++){
                res.add(matrix[srow][j]);
            }
            for(int i=srow+1; i<= erow ; i++){
                res.add(matrix[i][ecol]);
            }
            if (srow < erow) {
                for (int j = ecol - 1; j >= scol; j--) {
                    res.add(matrix[erow][j]);
                }
            }
            if (scol < ecol) {
                for (int i = erow - 1; i >= srow + 1; i--) {
                    res.add(matrix[i][scol]);
                }
            }
            scol ++;
            srow++;
            ecol--;
            erow--;
        }
        return res;
    }
}