package july.race;

import java.util.ArrayList;
import java.util.List;

public class Class885 {

    public static void main(String[] args) {
        int [][] ans = spiralMatrixIII(5,6,1,4);
        for (int [] k : ans)
            System.out.println(k[0] + ", " + k[1]);
    }

    public static int[][] spiralMatrixIII(int rows, int cols, int rStart, int cStart) {
        int rightend = 1;
        int downend = 1;
        List<int []> res = new ArrayList<>();
        int step = 0;
        int count = 0;
        while (count <= rows * cols) {
            while (step <= rightend && rightend < cols) {
                int[] arr = new int[2];
                arr[0] = rStart;
                arr[1] = cStart++;
                res.add(arr);
                step++;
                count++;
            }
            rStart++;
            step = 0;
            while (step <= downend && downend < rows) {
                int arr[] = new int[2];
                arr[0] = rStart++;
                arr[1] = cStart;
                res.add(arr);
                step++;
                count++;
            }
            cStart--;
            step = 0;
            int leftend = rightend + 1;
            while (step <= leftend && leftend >= 0) {
                int[] arr = new int[2];
                arr[0] = rStart;
                arr[1] = cStart--;
                res.add(arr);
                step++;
                count++;
            }
            rStart++;
            step = 0;
            rightend = leftend + 1;
            int upend = downend + 1;
            while (step <= upend && upend >= 0) {
                int[] arr = new int[2];
                arr[0] = rStart--;
                arr[1] = cStart;
                res.add(arr);
                step++;
                count++;
            }
            downend = upend + 1;
        }
        int [][]ans = new int[res.size()][2];
        for (int i = 0; i < res.size(); i++) {
            ans[i][0] = res.get(i)[0];
            ans[i][1] = res.get(i)[1];
        }
        return ans;
    }

}
