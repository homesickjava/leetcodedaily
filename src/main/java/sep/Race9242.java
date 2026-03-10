package sep;

import java.util.*;

public class Race9242 {

    public static void main(String[] args) {
        int[][] path = new int[][] {{0,3},{1,0},{1,3},{2,0},{3,0},{3,2}};
        int ans = transportationHub(path);
        System.out.println(ans);
    }

    public static int transportationHub(int[][] path) {
        if (path == null || path.length == 0) {
            return -1;
        }
        Map<Integer, int[]> map = new HashMap<>();
        Set<Integer> set = new HashSet<>();
        for (int kk[] : path) {
            if (!map.containsKey(kk[0])) {
                int inout[] = new int[2];
                inout[0] = 0; //入度
                inout[1] = 1; //出度
                map.put(kk[0], inout);
            } else {
                int inout[] = map.get(kk[0]);
                inout[1]++;
                map.put(kk[0], inout);
            }

            if (kk[0] != kk[1]) {
                if (!map.containsKey(kk[1])) {
                    int inout[] = new int[2];
                    inout[0] = 1; //入度
                    inout[1] = 0; //出度
                    map.put(kk[1], inout);
                } else {
                    int inout[] = map.get(kk[1]);
                    inout[0]++;
                    map.put(kk[1], inout);
                }
            }
            set.add(kk[0]);
            set.add(kk[1]);
        }

        int maxdegree = set.size() - 1;
        for (int key : map.keySet()) {
            int[] arr = map.get(key);
            if (arr[0] == maxdegree && arr[1] == 0) {
                return key;
            }
        }
        return -1;
    }

    class Node{
        int val;
        int in;
        int out;
        public Node(int val, int in, int out) {
            this.val = val;
            this.in = in;
            this.out = out;
        }
    }
}
