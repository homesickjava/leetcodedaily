package sep;

public class Interview0109 {

    public static void main(String[] args) {
        System.out.println(isFlipedString("waterbottle", "erbottlewat"));
    }

    public static boolean isFlipedString(String s1, String s2) {
        if (s1 == null && s2 == null) {
            return true;
        }
        if (s1 == null || s2 == null) {
            return false;
        }
        if (s1.length() != s2.length()) {
            return false;
        }
        String dualS = s1 + s1;
        for (int i = 0; i < dualS.length(); i++) {
            char s = dualS.charAt(i);
            if (s == s2.charAt(0)) {
                if (dualS.substring(i, i + s1.length()).equals(s2)) {
                    return true;
                } else {
                    return false;
                }
            }
        }
        return false;
    }

}
