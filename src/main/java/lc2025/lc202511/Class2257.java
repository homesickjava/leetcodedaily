package lc2025.lc202511;

public class Class2257 {

    public static void main(String[] args) {
        int m = 4, n = 6, guards[][] = {{0,0},{1,1},{2,3}}, walls[][] = {{0,1},{2,2},{1,4}};
        System.out.println(countUnguarded(m, n, guards, walls));
    }

    public static int countUnguarded(int m, int n, int[][] guards, int[][] walls) {
        int ans = 0, k = 0;
        return 0;
    }

    class SegTree2257 {
        boolean valrow[];
        boolean valcol[];
        int guards[][];
        int walls[][];
        public SegTree2257(int m, int n){
            valrow = new boolean[m];
        }
        public void pushDown(int i) {

        }
    }
}
