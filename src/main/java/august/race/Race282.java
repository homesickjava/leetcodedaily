package august.race;

public class Race282 {

    public static void main(String[] args) {
        System.out.println(removeStars("leet**cod*e"));
    }

    public static String removeStars(String s) {
        StringBuilder sb = new StringBuilder(s);
        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) == '*') {
                sb.deleteCharAt(i);
                sb.deleteCharAt(i - 1);
                i = i - 2;
            }
        }
        return sb.toString();
    }

}
