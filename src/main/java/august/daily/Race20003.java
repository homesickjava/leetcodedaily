package august.daily;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Race20003 {


    public String shiftingLetters(String s, int[][] shifts) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int shift[] : shifts) {
            if (list.isEmpty()) {
                list.add(shift[0]);
                list.add(shift[1]);
                list.add(shift[2]);
            } else {
                if (shift[2] == list.get(2)) {
                    if (shift[0] > list.get(1) || list.get(0) > shift[1]) {
                        list.remove(2);
                        list.add(shift[0]);
                        list.add(shift[1]);
                        list.add(shift[2]);
                    } else if ((shift[0] > list.get(0) && shift[0] < list.get(1)) ||
                            (list.get(0) > shift[0] && list.get(0) < shift[1])) {
                        int l = Math.min(shift[0], list.get(0));
                        int r = Math.max(shift[1], list.get(1));
                        list.clear();
                        list.add(l);
                        list.add(r);
                        list.add(shift[2]);
                    }
                } else {
                    if (shift[0] > list.get(1) || list.get(0) > shift[1]) {

                    }
                }
            }
        }
        return "";
    }



    class SegTree {
        int arr[];
        int parent[];
        boolean update[];

        public SegTree(int[][] shifts) {
            int N = 5 * 10000 + 1;
            arr = new int[N<<2];
            parent = new int[N << 2];
            update = new boolean[N << 2];
            for (int i = 0; i < N; i++) {
                arr[i] = i;
                parent[i] = i;
            }
            build(0, N, 1);
        }

        public void build(int l, int r, int rt) {
            if (l == r) {
                arr[rt] = arr[l];
                parent[rt] = arr[l];
                return;
            }
            int mid = (l + r) >> 1;
            build(l, mid, rt << 1);
            build(mid + 1, r, rt << 1 | 1);
            pushUp(1);
        }

        public void pushUp(int rt) {

        }

        public void update(int L, int R, int l, int r, int rt, int statusL, int statusl) {
            if (l <= L && r <= R) {
                if (statusL == statusl) {

                } else {

                }
            }
        }
    }

}
