package july.daily;

public class Class302 {

    public static void main(String[] args) {
        char[][] image = new char[][]{{'0','0','1','0'},{'0','1','1','0'},{'0','1','0','0'}};
//        char[][] image = new char[][]{{'0','1'}};
        System.out.println(minArea2(image, 0, 1));
    }

    public static int minArea2(char[][] image, int x, int y) {
        return process(image, 0, 0, 0,0);
    }

    public static int process(char[][] image, int l, int r, int u, int d) {
        int midud = (l + r) >> 1;
        int midlr = (u + d) >> 1;
        if (image[midlr][u] == '1') {
            l = Math.min(l, midlr);
            r = Math.max(r, midlr);
            u = Math.max(u, midud);
            d = Math.min(d, midud);
        }
        return -1;
    }

    // O(m*n)
    public static int minArea(char[][] image, int x, int y) {
        int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE;
        for (int i = 0; i < image.length; i++) {
            for (int j = 0; j < image[0].length; j++) {
                if (image[i][j] == '1') {
                    minX = Math.min(minX, i);
                    maxX = Math.max(maxX, i);
                    minY = Math.min(minY, j);
                    maxY = Math.max(maxY, j);
                }
            }
        }
        return (maxX - minX + 1) * (maxY - minY + 1);
    }

}
