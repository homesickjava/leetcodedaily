package oct;

import java.util.Arrays;
import java.util.Comparator;

public class Class1620 {

    public static void main(String[] args) {
        int[][] towers = new int[][]{{1,2,13},{2,1,7},{0,1,9}};
        int []ans = bestCoordinate(towers, 1);
        System.out.println(ans[0] + ", " + ans[1]);
    }

    public static int[] bestCoordinate(int[][] towers, int radius) {
        if (towers.length == 1) {
            if (towers[0][2] == 0) {
                return new int[]{0,0};
            } else {
                return Arrays.copyOf(towers[0], 2);
            }
        }
        Arrays.sort(towers, new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                return o1[0] == o2[0] ? o1[1] - o2[1] : o1[0] - o2[0];
            }
        });
        int pow = 0;
        int max = 0;
        int ans[] = new int[2];
        int maxX = 0, maxY = 0;
        for (int []arr : towers) {
            maxX = Math.max(maxX, arr[0]);
            maxY = Math.max(maxY, arr[1]);
        }
        for (int i = 0; i <= maxX; i++) {
            for (int j = 0; j <= maxY; j++) {
                int[] tow = new int[]{i,j};
                for (int k = 0; k < towers.length; k++) {
                    double d = Math.sqrt(Math.pow(tow[0] - towers[k][0], 2) + Math.pow(tow[1] - towers[k][1], 2));
                    if (d <= radius) {
                        pow += towers[k][2] / (1 + d);
                    }
                }
                if (pow > max) {
                    ans = Arrays.copyOf(tow, 2);
                }
                max = Math.max(max, pow);
                pow = 0;
            }
        }
        return ans;
    }

}
