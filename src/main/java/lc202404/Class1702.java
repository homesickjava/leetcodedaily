package lc202404;

public class Class1702 {

    public static void main(String[] args) {
        System.out.println(maximumBinaryString("1100"));
    }

    public static String maximumBinaryString(String binary) {
        int N = binary.length();
        int idx = binary.indexOf("0");
        if (idx < 0) return binary;
        int cnt = 0;
        for (int i = 0; i < N; i++) {
            if (binary.charAt(i) == '0')
                cnt++;
        }
        // 1. idx
        // 1. idx + cnt - 1
        // 0. idx + cnt
        // 1. N
        return "1".repeat(idx + cnt - 1) + "0" + "1".repeat(N - idx - cnt);
    }

}
