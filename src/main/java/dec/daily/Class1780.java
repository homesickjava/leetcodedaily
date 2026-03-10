package dec.daily;


public class Class1780 {

    public static void main(String[] args) {
        System.out.println(checkPowersOfThree(12));
    }

    public static int help[] = new int[]{
            1,
            3,
            9,
            27,
            81,
            243,
            729,
            2187,
            6561,
            19683,
            59049,
            177147,
            531441,
            1594323,
            4782969,
            14348907
    };

    public static boolean checkPowersOfThree(int n) {
        int k = 0;
        for (int i = 0; i < help.length; i++) {
            if (help[i] <= n) {
                k = i;
            } else {
                break;
            }
        }
        return process(n, k + 1, 0);
    }

    public static boolean process(int rest, int i, int status) {
        if (rest < 0) return false;
        if (rest == 0) return true;
        if (i < 0) return false;
        boolean f1 = false, f2 = false;
        f1 = process(rest, i - 1, status);
        rest = rest - help[i];
        status = status | (1 << i);
        f2 = process(rest, i - 1, status);
        return f1 | f2;
    }
}
