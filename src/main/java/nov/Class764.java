package nov;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Class764 {

    public static void main(String[] args) {
        int [][]mines = new int[][]{{0,0},{0,2},{1,0},{1,1},{1,2},{2,2}};
        System.out.println(orderOfLargestPlusSign(3, mines));
    }

    public static int orderOfLargestPlusSign(int n, int[][] mines) {
        Set<Integer> set = new HashSet<>();
        for (int []arr : mines) {
            set.add(arr[0] * n + arr[1]);
        }

        int left[][] = new int[n][n];
        int right[][] = new int[n][n];
        int top[][] = new int[n][n];
        int buttom[][] = new int[n][n];
        for (int i = 0; i < n; i++) {
            left[i][0] = set.contains(i * n) ? 0 : 1;
            for (int j = 1; j < n; j++) {
                left[i][j] = set.contains(i * n + j) ? 0 : left[i][j - 1] + 1;
            }

            right[i][n - 1] = set.contains(i * n + (n - 1)) ? 0 : 1;
            for (int j = n - 2; j >= 0; j--) {
                right[i][j] = set.contains(i * n + j) ? 0 : right[i][j + 1] + 1;
            }
        }

        for (int i = 0; i < n; i++) {
            top[0][i] = set.contains(i) ? 0 : 1;
            for (int j = 1; j < n; j++) {
                top[j][i] = set.contains(j * n + i) ? 0 : top[j - 1][i] + 1;
            }
            buttom[n - 1][i] = set.contains((n - 1) * n + i) ? 0 : 1;
            for (int j = n - 2; j >= 0; j--) {
                buttom[j][i] = set.contains(j * n + i) ? 0 : buttom[j + 1][i] + 1;
            }
        }

        int max = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int ans = Math.min(Math.min(left[i][j], right[i][j]),
                 Math.min(top[i][j], buttom[i][j]));
                max = Math.max(ans, max);
            }
        }
        return max;
    }

    public static int orderOfLargestPlusSign2(int n, int[][] mines) {
        int max = Integer.MIN_VALUE;
        int [][]轴距 = new int[n][n];
        int distance = n;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                distance = Math.min(i, n - 1 - i);
                distance = Math.min(distance, j);
                distance = Math.min(distance, n - 1 - j);
                轴距[i][j] = distance;
            }
        }

        List<Node> list = new ArrayList<>();

        for (int zj[] : mines) {
            轴距[zj[0]][zj[1]] = -1;
            list.add(new Node(zj[0], zj[1]));
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (!list.contains(new Node(i, j))) {
                    for (int k = 0; k < mines.length && (mines[k][0] == i || mines[k][1] == j) ; k++) {
                        if (i < mines[k][0]) {
                            轴距[i][j] = Math.min(i, mines[k][0] - i);
                        } else {
                            轴距[i][j] = Math.min(轴距[i][j], n - 1 - i);
                            轴距[i][j] = Math.min(轴距[i][j], i - mines[k][0]);
                        }
                        if (j < mines[k][1]) {
                            轴距[i][j] = Math.min(j, mines[k][1] - j);
                        } else {
                            轴距[i][j] = Math.min(轴距[i][j], n - 1 - j);
                            轴距[i][j] = Math.min(轴距[i][j], j - mines[k][1]);
                        }
                        max = Math.max(max, 轴距[i][j]);
                        max = Math.max(max, 轴距[mines[k][0]][mines[k][1]]);
                    }
                }
            }
        }
        return max + 1;
    }

    static class Node {
        int x;
        int y;
        public Node(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            return this.x == ((Node)o).x && this.y == ((Node)o).y;
        }
    }
}
