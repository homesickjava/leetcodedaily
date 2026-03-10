package lc2025.lc202507;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Class3169 {

    public static void main(String[] args) {
        int days = 14;
        int [][]meetings = new int[][]{{6,11},{7,13},{8,9},{5,8},{3,13},{11,13},{1,3},{5,10},{8,13},{3,9}};
        System.out.println(countDays(days, meetings));
    }

    public static int countDays(int days, int[][] meetings) {
        Arrays.sort(meetings, (a, b) -> a[0] - b[0]);
        int res = 0;

        return res;
    }
}
