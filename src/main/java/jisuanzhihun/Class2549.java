package jisuanzhihun;

import java.util.HashSet;
import java.util.Set;

public class Class2549 {

    public static void main(String[] args) {
        System.out.println(distinctIntegers(5));
    }

    public static int distinctIntegers(int n) {
        return Math.max(n - 1, 1);
    }
}
