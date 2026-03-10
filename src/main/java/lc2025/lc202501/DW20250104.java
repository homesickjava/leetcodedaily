package lc2025.lc202501;

import java.util.regex.Pattern;

public class DW20250104 {

    public static void main(String[] args) {
        String s = "luck", p = "u*";
        System.out.println(hasMatch(s, p));
    }

    public static boolean hasMatch(String s, String p) {
        String[] parr = p.split("\\*");
        if (parr.length == 2 && parr[0].length() > 0 && parr[1].length() > 0) {
            int idx1 = s.indexOf(parr[0]), idx2 = s.lastIndexOf(parr[1]);
            if (idx1 >= 0 && idx2 >= 0 && idx2 > idx1) {
                return true;
            } else {
                return false;
            }
        } else if ((parr.length == 2 && (parr[0].length() == 0 || parr[1].length() == 0)) ||
                  parr.length == 1) {
            if (parr.length == 2 && parr[0].length() == 0) {
                return s.indexOf(parr[1]) >= 0;
            } else if (parr.length == 2 && parr[1].length() == 0) {
                return s.indexOf(parr[0]) >= 0;
            } else if (parr.length == 1) {
                return s.indexOf(parr[0]) >= 0;
            }
        } else {
            return true;
        }
        return false;
    }







}
