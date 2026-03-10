package july.race;

public class Race242 {
    public static void main(String[] args) {
//        int[][] grid = new int[][]{{11,1},{1,11}};//{{3,1,2,2},{1,4,4,5},{2,4,2,2},{2,4,2,2}};//{{3,2,1},{1,7,6},{2,7,7}};
        int[][] grid = new int[][]{{3,2,1},{1,7,6},{2,7,7}};
        System.out.println(equalPairs(grid));
    }

    public static int equalPairs(int[][] grid) {
        int res = 0;
        String srow[] = new String[grid.length];
        String scol[] = new  String[grid[0].length];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                scol[i] += grid[i][j] + "#";
            }
        }
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                srow[i] += grid[j][i] + "#";
            }
        }
        for (int i = 0; i < srow.length; i++) {
            String row = srow[i];
            for (int j = 0; j < scol.length; j++) {
                String col = scol[j];
                if (row.equals(col))
                    res++;
            }
        }

        return res;
    }

}
