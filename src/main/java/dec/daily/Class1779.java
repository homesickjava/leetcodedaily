package dec.daily;

public class Class1779 {

    public static void main(String[] args) {
        int [][]points = new int[][]{{1,2},{3,1},{2,4},{2,3},{4,4}};
        System.out.println(nearestValidPoint(3, 4, points));
    }

    public static int nearestValidPoint(int x, int y, int[][] points) {
        int minDist = Integer.MAX_VALUE;
        int ans = -1;
        for (int i = 0; i < points.length; i++) {
            int []p = points[i];
            if ((p[0] == x || p[1] == y)
                    && minDist > Math.abs(p[0] - x) + Math.abs(p[1] - y)) {
                minDist = Math.abs(p[0] - x) + Math.abs(p[1] - y);
                ans = i;
            }
        }
        return ans;
    }


}
