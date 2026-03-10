package j202308.hwod;

import java.util.*;

public class Class1222 {

    public static void main(String[] args) {
        int queens[][] = {{0,0},{1,1},{2,2},{3,4},{3,5},{4,4},{4,5}}, king[] = {3,3};
        List<List<Integer>> ans = queensAttacktheKing(queens, king);
        for (List<Integer> list : ans) {
            System.out.println(list.get(0) + "," + list.get(1));
        }
    }

    public static List<List<Integer>> queensAttacktheKing2(int[][] queens, int[] king) {
        int n = queens.length, x = king[0], y = king[1];
        List<List<Integer>> ans = new ArrayList<>();
        boolean [][][]flag = new boolean[n][2][4];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 2; j++) {
                Arrays.fill(flag[i][j], true);
            }
        }
        for (int i = 0; i < n; i++) {
            if ((queens[i][0] ^ x) == 0 || (queens[i][1] ^ y) == 0 ||
                    (x - queens[i][0] == y - queens[i][1]) || (x - queens[i][0] == queens[i][1] - y)) {
                List<Integer> list = new ArrayList<>();
                list.add(queens[i][0]);
                list.add(queens[i][1]);
                ans.add(list);
            }
        }
        return ans;
    }


    public static List<List<Integer>> queensAttacktheKing(int[][] queens, int[] king) {
        int n = queens.length, x = king[0], y = king[1];
        List<List<Integer>> ans = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < n; i++) {
            set.add(queens[i][0] * 8 + queens[i][1]);
        }
        Set<Integer> res = new HashSet<>();
        boolean f1 = false, f2 = false, f3 = false, f4 = false;
        int pos = x * 8 + (y - 1);
        while (pos >= 0) {
            if (set.contains(pos) && !res.contains(pos)) {
                if ((!f1 && x == pos / 8) || (!f3 && y == pos % 8) || (!f2 && y - pos % 8 == x - pos / 8) || (!f4 && y - pos % 8 == pos / 8 - x)) {
                    if (x == pos / 8) f1 = true;
                    else if (y == pos % 8) f3 = true;
                    else if (y - pos % 8 == x - pos / 8) f2 = true;
                    else f4 = true;
                    List<Integer> list = new ArrayList<>();
                    list.add(pos / 8);
                    list.add(pos % 8);
                    ans.add(list);
                    res.add(pos);
                    if (f1 && f2 && f3 && f4) break;
                }
            }
            pos--;
        }
        f1 = false; f2 = false; f3 = false; f4 = false;
        pos = x * 8 + (y + 1);
        while (pos < 64) {
            if (set.contains(pos) && !res.contains(pos)) {
                if ((!f1 && x == pos / 8) || (!f3 && y == pos % 8) || (!f2 && y - pos % 8 == x - pos / 8)  || (!f4 && y - pos % 8 == pos / 8 - x)) {
                    if (x == pos / 8) f1 = true;
                    else if (y == pos % 8) f3 = true;
                    else if (y - pos % 8 == x - pos / 8) f2 = true;
                    else f4 = true;
                    List<Integer> list = new ArrayList<>();
                    list.add(pos / 8);
                    list.add(pos % 8);
                    ans.add(list);
                    res.add(pos);
                    if (f1 && f2 && f3 && f4) break;
                }
            }
            pos++;
        }
        return ans;
    }

}
