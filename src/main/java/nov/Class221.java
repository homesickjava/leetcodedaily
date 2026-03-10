package nov;



public class Class221 {

    public static void main(String[] args) {
        char[][] matrix = new char[][]{{'1','1','1','1'},{'1','1','1','1'},{'1','1','1','1'}};//,{'1','1','1','1','1'},{'0','0','1','1','1'}};
                //{{'1','0','1','0','0'},{'1','0','1','1','1'},{'1','1','1','1','1'},{'1','0','0','1','0'}};//{{'0','1'},{'0','1'}};//{{'0'}};//
        System.out.println(maximalSquare(matrix));
    }

    public static int maximalSquare(char[][] matrix) {
        int ans = 0;
        int arr[][] = new int[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                arr[i][j] = matrix[i][j] - '0';
            }
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if (arr[i][j] == 1) {
                    ans = Math.max(ans, process(arr, i, j, i + 1, j + 1, 1));
                }
            }
        }
        return ans * ans;
    }

    public static int process(int [][]matrix, int si, int sj, int i, int j, int r) {
        if (i > matrix.length - 1 || j > matrix[0].length - 1) {
            return r;
        }
        for (int k = si; k <= i && k < matrix.length; k++) {
            if (matrix[k][j] == 0) {
                return r;
            }
        }
        for (int k = sj; k <= j && k < matrix[0].length; k++) {
            if (matrix[i][k] == 0) {
                return r;
            }
        }
        int ans = r + 1;
        ans = Math.max(ans, process(matrix, si, sj, i + 1, j + 1, ans));
        return ans;
    }

}
