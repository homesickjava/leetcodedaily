package dec;

import java.util.ArrayList;
import java.util.List;

public class Class54 {

    public static void main(String[] args) {
        int[][] matrix = new int[][]{{1,2,3,4},{5,6,7,8},{9,10,11,12}};
        List<Integer> ans = spiralOrder(matrix);
        for (int k : ans)
            System.out.println(k);
    }

    public static List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> list = new ArrayList<>();
        int row = matrix.length, col = matrix[0].length;
        int up = 0, right = col - 1, down = row - 1, left = 0;
        int i = 0, j = -1;
        while (up < col && right >= 0 && down >= 0 && left < row) {
            for (j = j + 1; j <= right; j++) {      // i = 0, j = col - 1
                list.add(matrix[i][j]);
            }
            j--;
            if (up == down) break;
            up++;
            for (i = i + 1; i <= down; i++) {  // i = row - 1, j = col - 1
                list.add(matrix[i][j]);
            }
            i--;
            if (left == right) break;
            right--;
            for (j = j - 1; j >= left; j--) {
                list.add(matrix[i][j]);
            }
            j++;
            if (up == down) break;
            down--;
            for (i = i - 1; i >= up; i--) {
                list.add(matrix[i][j]);
            }
            i++;
            if (left == right) break;
            left++;
        }
        return list;
    }

}
