package oct;


public class Class902 {

    public int atMostNGivenDigitSet(String[] digits, int n) {
        int ans = 0;
        int N = digits.length;
        int M = String.valueOf(n).length();
        for (int i = 0; i < N; i++) {
            if (digits[i].length() <= M) {
                String s = digits[i].repeat(M - digits[i].length());

            }
        }
        return ans;
    }

}
