package LeetCode.Arrays.Miscellaneous;

public class Increment_Submatrices_by_One {

    public static void main(String[] args) {
        Increment_Submatrices_by_One classObj = new Increment_Submatrices_by_One();

        int n = 3;
        int[][] queries = new int[][]{{1, 1, 2, 2}, {0, 0, 1, 1}};

        int[][] res = classObj.rangeAddQueries(n, queries);

        for (int i = 0; i < res.length; i++) {
            System.out.println(i + " : ");
            for (int j = 0; j < res.length; j++) {
                System.out.print(res[i][j] + ", ");
            }
            System.out.println();
        }
    }

    public int[][] rangeAddQueries(int n, int[][] queries) {
        int[][] matrix = new int[n][n];

        for (int[] query : queries) {
            int row1 = query[0], col1 = query[1];
            int row2 = query[2], col2 = query[3];

            fillMatrix(matrix, row1, col1, row2, col2);
        }

        return matrix;
    }

    private void fillMatrix(int[][] matrix, int row1, int col1, int row2, int col2) {

        while (row1 <= row2) {
            int currCol = col1;
            while (currCol <= col2) {
                matrix[row1][currCol]++;
                currCol++;
            }
            row1++;
        }
    }

}
