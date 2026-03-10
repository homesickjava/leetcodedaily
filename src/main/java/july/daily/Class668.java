package july.daily;

import java.util.ArrayList;
import java.util.List;

public class Class668 {

    public int findKthNumber(int m, int n, int k) {
        int []arr = new int[m * n];
        int idx = 0;
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n ; j++) {
                arr[idx++] = i * j;
            }
        }
        return -1;
    }

    public List<Integer> process(int i, int j) {
        List<Integer> list = new ArrayList<>();
        if (i == 1)
            list.add(j);
        if (j == 1)
            list.add(i);


        return list;

    }
}
