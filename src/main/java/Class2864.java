public class Class2864 {

    public static void main(String[] args) {

    }

    public static String maximumOddBinaryNumber(String s) {
        int cnt = 0;
        for (char c : s.toCharArray())
            if (c == '1')
                cnt++;

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < cnt - 1; i++) {
            sb.append("1");
        }
        for (int i = 0; i < s.length() - cnt; i++) {
            sb.append("0");
        }
        return sb.append("1").toString();
    }
}
