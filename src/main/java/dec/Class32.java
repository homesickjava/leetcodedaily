package dec;

import java.lang.annotation.ElementType;

public class Class32 {

    public static void main(String[] args) {
        System.out.println(longestValidParentheses(")()())"));
    }

    public static int longestValidParentheses(String s) {
        int n = s.length();

        return 0;
    }

    public int process(char[] arr, int i, int j, int count) {
        if (count == 0) {
            return j - i + 1;
        }
        if (j == arr.length) {
            return j - i - count + 1;
        }
        int ans = 0;
        if (arr[j + 1] == '(')
            ans = process(arr, i, j + 1, count + 1);
        else
            ans = process(arr, i, j + 1, count + 1);
        return ans;
    }
}
