package lc2025.lc202509;

public class Class407 {

    public static void main(String[] args) {
        int [][]heightMap = {{1,4,3,1,3,2},{3,2,1,3,2,4},{2,3,3,2,3,1}};
        System.out.println(trapRainWater(heightMap));
    }

    public static int trapRainWater(int[][] heightMap) {
        int N = heightMap.length, M = heightMap[0].length;
        int minWater = Integer.MAX_VALUE;
        int res = 0;
        process(1, 1, heightMap);
        return res;
    }

    public static int process(int l, int r, int[][]heightMap) {
        int height = 0;
        for (int i = 0; i < heightMap.length; i++) {
            for (int j = 0; j < heightMap[0].length; j++) {
                height = Math.max(height, heightMap[i][j]);
            }
        }
        return 0;
    }

}
