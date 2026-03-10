package sep;

import java.util.ArrayList;
import java.util.List;

public class Race9243 {

    public static void main(String[] args) {
        String[] plate = new String[]{"..E.",".EOW","..W."};
        int[][] ans = ballGame(4, plate);
        System.out.println(ans);
    }

    public static int[][] ballGame(int num, String[] plate) {
        if (plate == null || plate.length == 0) {
            return null;
        }
        char arr[][] = new char[plate.length][plate[0].length()];
        for (int i = 0; i < plate.length; i++) {
            arr[i] = plate[i].toCharArray();
        }
        for (int k = 0; k < arr.length; k++) {
            for (int m = 0; m < arr[0].length; m++) {
                if (k == 0 || k == arr.length - 1 || m == 0 || m == arr[0].length - 1) {
                    if (arr[k][m] == '.' &&
                            !((k == 0 && m == 0) || (k == 0 && m == arr.length - 1) ||
                                    (k == arr[0].length - 1 && m == 0) || (m == arr.length - 1 && k == arr[0].length - 1))) {
                        process(arr, num, k, m, num);
                    }
                }
            }
        }
        int [][]res = new int[ans.size()][2];
        for (int i = 0; i < ans.size(); i++) {
            int mm[] = ans.get(i);
            if (mm != null) {
                res[i] = mm;
            }
        }
        return res;
    }

    static List<int []> ans = new ArrayList<>();
    public static List<int[]> process(char[][] arr, int num, int i, int j, int rest) {
        if (rest > num || i < 0 || i > arr.length || j < 0 || j > arr[0].length) {
            return null;
        }
        if (arr[i][j] == 'O') {
            ans.add(new int[]{i, j});
        }
        else if (arr[i][j] == 'E') {
            process(arr, num, i, j + 1, rest + 1);
            process(arr, num, i + 1, j, rest + 1);
        }
        else if (arr[i][j] == 'W') {
            process(arr, num, i - 1, j, rest + 1);
            process(arr, num, i, j - 1, rest + 1);
        }
        else {
            process(arr, num, i + 1, j, rest + 1);
            process(arr, num, i - 1, j, rest + 1);
            process(arr, num, i, j + 1, rest + 1);
            process(arr, num, i, j - 1, rest + 1);
        }
        return ans;
    }
}
