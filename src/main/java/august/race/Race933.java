package august.race;

import java.util.*;

public class Race933 {

    public static void main(String[] args) {
        int[][] mat = new int[][]{{1,0,1,0,0,0,0,0},{0,0,0,1,1,0,0,1},{0,0,1,1,1,1,1,1},{0,1,0,0,1,1,0,1},{0,1,0,0,1,0,0,0}}; //{{0,0,0}, {1,0,1}, {0,1,1}, {0,0,1}}; //{{1}, {0}};
        System.out.println(maximumRows(mat, 5));
    }

    public static int maximumRows(int[][] mat, int cols) {
        int arr[] = mat[0];
        int ans = 0;
        for (int i = 1; i < mat.length; i++) {
            int count = 0;
            for (int k = 0; k < mat[0].length; k++) {
                arr[k] = arr[k] ^ mat[i][k];
                if (arr[k] == 1) {
                    count++;
                }
            }
            if (count <= cols) {
                ans++;
            } else {
                arr = mat[i];
            }
        }
        return ans;
    }

    public static int maximumRows2(int[][] mat, int cols) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < mat.length; i++) {
            map.put(i, new ArrayList<>());
            for (int j = 0; j < mat[0].length; j++) {
                if (mat[i][j] == 1) {
                    map.get(i).add(j);
                }
            }
        }
        int ans = 0;
        Set<Integer> set = new HashSet<>();
        Map<Integer, List<Integer>> finalMap = new LinkedHashMap<>();
        map.entrySet().stream()
                .sorted(Map.Entry.<Integer, List<Integer>>comparingByValue((a, b) -> a.size() - b.size()))
                .forEachOrdered(e->finalMap.put(e.getKey(), e.getValue()));
        for (int k : finalMap.keySet()) {
            if (finalMap.get(k).size() == 0) {
                ans++;
            } else {
                if (cols >= 0) {
                    List<Integer> li = finalMap.get(k);
                    if (set.contains(li)) {
                        ans++;
                    } else {
                        for (int m : li) {
                            if (!set.contains(m)) {
                                set.add(m);
                                cols--;
                            }
                        }
                        if (cols >= 0) {
                            ans++;
                        }
                    }
                }
            }
        }
        return ans;
    }


}
