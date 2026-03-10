package oct;

public class Class921 {

    public static void main(String[] args) {
        System.out.println(minAddToMakeValid("()))(("));
    }

    public static int minAddToMakeValid(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        if (s.indexOf("()") >= 0) {
            while (s.indexOf("()") >= 0) {
                s = s.replaceAll("\\(\\)", "");
            }
        }
        return s.length();
    }

}
