package nov;

import java.util.Arrays;

public class Class1758 {

    public static void main(String[] args) {
        System.out.println(minOperations("1111"));
    }

    public static int minOperations(String s) {
        char []str = s.toCharArray();
        char[] copy = Arrays.copyOf(str, str.length);
        copy[0] = copy[0] == '0' ? '1' : '0';
        return Math.min(1 + process(copy, 1), process(str, 1));
    }

    public static int process(char[] str, int i) {
        if (i == str.length) {
            return 0;
        }
        if (str[i - 1] == str[i]) {
            str[i] = str[i - 1] == '0' ? '1' : '0';
            return 1 + process(str, i + 1);
        } else {
            return process(str, i + 1);
        }
    }

}
