package lc2025.lc202501;

import java.util.Arrays;

public class Class680 {

    public static void main(String[] args) {
        System.out.println(validPalindrome("eccer"));
    }

    public static boolean validPalindrome(String s) {
        char[] arr = s.toCharArray();
        int LEN = arr.length, i = 0, j = LEN - 1;
        while (i < j) {
            if (arr[i] != arr[j]) {

            }
            i++;
            j--;
        }
        return false;
    }
}
