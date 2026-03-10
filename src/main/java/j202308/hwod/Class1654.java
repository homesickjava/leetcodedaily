package j202308.hwod;

public class Class1654 {

    public static void main(String[] args) {
        int forbidden[] = new int[]{1,6,2,14,5,17,4};
        System.out.println(minimumJumps(forbidden, 16, 9, 7));
    }

    public static int minimumJumps(int[] forbidden, int a, int b, int x) {
        return process(forbidden, a, b, x, 1, a, 1);
    }

    public static int process(int[] forbidden, int a, int b, int x, int steps, int cur, int dir) {
        if (cur == x) return steps;
        for (int k = 0; k < forbidden.length; k++) {
            if (cur == forbidden[k])
                return -1;
        }
        if (x % a == 0) {
            return x / a;
        } else {
            for (int k = 0; k < a; k++) {
                for (int m = 0; m < b; m++) {
                    if (x % (a * k - b * m) == 0) {
                        return 2 * (x / (a * k - b * m));
                    }
                }
            }
            return -1;
        }
    }



}
