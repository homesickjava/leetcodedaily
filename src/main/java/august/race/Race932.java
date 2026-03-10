package august.race;

public class Race932 {

    public static void main(String[] args) {
        System.out.println(isStrictlyPalindromic(9));
    }

    public static boolean isStrictlyPalindromic(int n) {
        int jinzhi = 2;
        outer:
        while (jinzhi <= n - 2) {
            String bi = Integer.toString(n, jinzhi);
            for (int i = 0; i < bi.length() / 2; i++) {
                if (bi.charAt(i) == bi.charAt(bi.length() - i - 1)) {
                    if (i == bi.length() / 2 - 1) {
                        if (jinzhi == n - 2) {
                            return true;
                        } else {
                            jinzhi++;
                            continue outer;
                        }
                    }
                } else {
                    return false;
                }
            }
            jinzhi++;
        }
        return false;
    }


}
