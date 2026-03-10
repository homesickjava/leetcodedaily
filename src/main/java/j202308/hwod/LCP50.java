package j202308.hwod;

public class LCP50 {

    public static void main(String[] args) {
        int gem[] = {0,2,5,4}, operations[][] = {{3,2},{3,2},{1,3},{0,2},{3,0},{3,1},{0,3},{2,1},{3,0}};
        System.out.println(giveGem(gem, operations));
    }

    public static int giveGem(int[] gem, int[][] operations) {
        int n = gem.length, m = operations.length;
        int max = 0, min = Integer.MAX_VALUE;
        for (int i = 0; i < m; i++) {
            int x = operations[i][0], y = operations[i][1];
            int res = gem[x] % 2 == 0 ? gem[x] / 2 : (gem[x] - 1) / 2;
            gem[x] -= res;
            gem[y] += res;
        }
        for (int i = 0; i < n; i++) {
            max = Math.max(max, gem[i]);
            min = Math.min(min, gem[i]);
        }
        return max - min;
    }


}
