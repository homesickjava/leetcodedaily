package lc2026.lc202603;

import java.math.BigDecimal;
import java.math.BigInteger;

public class Class1689 {

    public static void main(String[] args) {
        System.out.println(minPartitions("27346209830709182346"));
    }

    public static int minPartitions(String n) {
        int N = 0;
        for (char c : n.toCharArray()) {
            N = Math.max(N, c - '0');
        }
        return N;
    }
}
