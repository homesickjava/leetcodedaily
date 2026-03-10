package jisuanzhihun;

import java.util.Locale;

public class Class2129 {

    public static void main(String[] args) {
        System.out.println(capitalizeTitle("capiTalIze tHe titLe"));
    }

    public static String capitalizeTitle(String title) {
        String[] arr = title.split(" ");
        StringBuilder sb = new StringBuilder();
        for (String s : arr) {
            if (s.length() == 1 || s.length() == 2) {
                sb.append(s.toLowerCase()).append(" ");
            } else {
                sb.append(s.substring(0, 1).toUpperCase())
                        .append(s.substring(1).toLowerCase())
                        .append(" ");
            }
        }
        return sb.substring(0, sb.length() - 1);
    }

}
