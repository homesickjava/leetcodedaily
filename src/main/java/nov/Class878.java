package nov;

public class Class878 {

    public int nthMagicalNumber(int n, int a, int b) {
        int k = n / a;
        int m = n / b;
        int w = n / (a * b);
        int M = k + m - w;
        if (M > n) {

        }
        return M;
    }

}
