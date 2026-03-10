package oct;

import java.util.*;

public class Class886 {

    public static void main(String[] args) {
        int [][]disli = new int[][] {{1,2},{1,3},{2,4}};
        System.out.println(possibleBipartition(4, disli));
    }

    public static boolean possibleBipartition(int n, int[][] dislikes) {
        if (n == 0 || dislikes == null || dislikes.length == 0) {
            return true;
        }
        if (dislikes[0][0] == dislikes[0][1]) {
            return false;
        }
        Arrays.sort(dislikes, new MyComparator());
        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();
        list1.add(dislikes[0][0]);
        list2.add(dislikes[0][1]);
        List<int[]> rest = new ArrayList<>();
        List<Integer> all = null;
        for (int i = 1; i < dislikes.length; i++) {
            int num1 = dislikes[i][0];
            int num2 = dislikes[i][1];
            if ((list1.contains(num1) && list1.contains(num2)) ||
                    (list2.contains(num1) && list2.contains(num2))) {
                return false;
            } else {
                all = new ArrayList<>();
                all.addAll(list1);
                all.addAll(list2);
                if (!all.contains(num1) && !all.contains(num2)) {
                    rest.add(dislikes[i]);
                } else {
                    addRest(dislikes[i], list1, list2, all, 1);
                }
            }
        }
        if (rest.size() > 0) {
            for (int []dist : rest) {
                addRest(dist, list1, list2, all, 2);
            }
        }
        list1.retainAll(list2);
        if (list1.size() > 0) {
            return false;
        }
        return true;
    }

    public static void addRest(int[] num, List<Integer> list1, List<Integer> list2, List<Integer> all, int i) {
        int num1 = num[0];
        int num2 = num[1];
        if (all.contains(num1) || all.contains(num2)) {
            if (list1.contains(num1) || list2.contains(num2)) {
                list2.add(num2);
                list1.add(num1);
            } else if (list2.contains(num1) || list1.contains(num2)) {
                list1.add(num2);
                list2.add(num1);
            }
            all.add(num1);
            all.add(num2);
        } else {
            if (i == 2) {
                list1.add(num1);
                list2.add(num2);
            }
        }
    }

    static class MyComparator implements Comparator<int []> {
        @Override
        public int compare(int[] o1, int[] o2) {
            return o1[1] == o2[1] ? o1[0] - o1[1] : o1[1] - o2[1];
        }
    }
}
