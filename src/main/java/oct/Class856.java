package oct;

import java.util.*;

public class Class856 {

    /**
     * "()"
     * "(())"
     * "()()"
     * "(()(()))"
     */
    public int scoreOfParentheses(String s) {
        int N = s.length();
        Stack<Character> stack = new Stack<>();
        int sum = 0;
        for (int i = 0; i < N; i++) {
            if (s.charAt(i) == '(') {
                stack.push('0');
            } else {
                char c = stack.pop();

            }
        }
        return sum;
    }

    /**
     * "()"
     * "(())"
     * "()()"
     * "(()(()))"
     */
    public static int process(String s, int L, int R, int sum) {
        if (L == s.length()) {
            return sum;
        }
        if (s.substring(L, R+1) == "()") {
            sum += 1;
            s = s.substring(0, L) + s.substring(R+1);
            sum += process(s, L + 1, R, sum);
        }
        return 0;
    }
}
