package nov.weekly;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class C1114 {


    //多个字符串数组，第一个字符串数组 s1 ['a1','a22','a3','a4','a55'……]
    //s2 ['b11','b2','b3','b44','b55'……]
    //s3 ['c1','c22','c33','c4','c5'^]
    //sn
    //长字符串，从sn中的元素组成的, 'b55','a4','c22','c1','c4','a22',
    //判断任何一个字符串是否和这个长字符串一样，由sn的元素组成的，且和长字符串一样，且从哪个sn取的顺序一样

    public static boolean isSame(String sn[][], String longStr, String compareStr) {
        //1, compareStr是由sn取出的
        //2, compareStr从sn取的顺序和longStr一样
        // longStr从sn里取0-多个
        Map<Integer, Integer> longMap = new HashMap<>();
        for (int i = 0; i < sn.length; i++) {
            for (int j = 0; j < sn[i].length; j++) {
                int idx = longStr.indexOf(sn[i][j]);
                if (idx >= 0) {
                    longMap.put(idx, i);
                }
            }
        }
        for(Map.Entry<Integer, Integer> entry : longMap.entrySet()) {
            int k = entry.getKey();
            int v = entry.getValue();
            boolean f = false;
            for (int i = 0; i < sn[v].length; i++) {
                if (compareStr.indexOf(sn[v][i]) >= 0 && compareStr.indexOf(sn[v][i]) == k) {
                    f = true;
                    break;
                }
            }
            if (!f)
                return false;
        }
        return true;
    }

}
