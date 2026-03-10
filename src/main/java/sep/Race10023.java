package sep;

public class Race10023 {

    public static void main(String[] args) {
        System.out.println(commonFactors(25,30));
    }

    public static int commonFactors(int a, int b) {
        int ans = 0;
        int num = 1;
        int max = Math.max(a, b);
        while (num <= max) {
            if (a % num == 0 && b % num == 0) {
                ans++;
            }
            num++;
        }
        return ans;
    }
}
