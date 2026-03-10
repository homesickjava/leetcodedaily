package dec;


public class Class168 {

    public static void main(String[] args) {
        System.out.println(convertToTitle(2147483647));
    }

    public static String convertToTitle(int columnNumber) {
        StringBuilder sb = new StringBuilder();
        while (columnNumber != 0) {
            columnNumber--;
            char tmp = (char)(columnNumber % 26 + 'A');
            sb.append(tmp);
            columnNumber /= 26;
        }
        return sb.reverse().toString();
    }

}
