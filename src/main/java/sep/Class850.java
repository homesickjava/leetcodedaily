package sep;

import java.util.ArrayList;
import java.util.List;

public class Class850 {

    public int rectangleArea(int[][] rectangles) {
        int []init = rectangles[0];
        List<int[]> list = new ArrayList<>();
        list.add(init);
        int ans = (init[2] - init[0]) * (init[3] - init[1]);
        /**
         * 第一种情况，完全不包含
         * 第二种情况，完全包含
         * 第三种情况，部分包含
         */
        for (int i = 1; i < rectangles.length; i++) {
            int[] rec = rectangles[i];
            boolean intersect = false;
            boolean contains = false;
            for (int li[] : list) {
                if (rec[0] >= li[2] || // rec完全在init的右侧
                        rec[2] <= li[0] || // rec完全在init的左侧
                        rec[1] >= li[3] || // rec完全在init的上侧
                        rec[3] <= li[1]   // rec完全在init的下侧
                ) {
                    //完全不包含 intersect = false
                } else {
                     if (rec[0] >= li[0] && rec[1] >= li[1] && rec[2] <= li[2] && rec[3] <= li[3]) {
                         // 完全包含
                     } else {
                         contains = true;
                     }
                     if (!contains) {
                         intersect = true;  // 如果不是完全包含，也不是完全不包含，那么就是部分包含
                         if (rec[0] > li[0] && rec[1] > li[1]) {

                         }
                     }
                }
            }
            if (!intersect) { // 完全不包含
                ans += (rec[2] - rec[0]) * (rec[3] - rec[1]);
                list.add(rec);
            } else if (!contains){ // 完全包含

            } else {
                //部分包含

            }
        }
        return -1;
    }

}
