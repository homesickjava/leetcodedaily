package lc202408.ximenzi;

public class ChrismasTree {

    public static void main(String[] args) {
        solution(5);
    }

    public static String solution(int height) {
        // дкет?аДДњТы
        int len = height * 2 + 1;
        for (int i = 0; i < height; i++) {
            String star = repeat("*", i * 2 + 1);
            String space = repeat(" ", (len - star.length())/2);
            System.out.println(space + star + space);
        }
        return null;
    }

    public static String repeat(String s, int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(s);
        }
        return sb.toString();
    }
}
