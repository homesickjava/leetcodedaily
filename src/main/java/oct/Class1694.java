package oct;

public class Class1694 {

    public static void main(String[] args) {
        System.out.println(reformatNumber("9964-"));
    }

    public static String reformatNumber(String number) {
        number = number.replaceAll("-","").replaceAll(" ", "");
        int N = number.length();
        if (number == null) {
            return null;
        }
        if (N < 4) {
            return number;
        } else if (N == 4) {
            return number.substring(0,2) + "-" + number.substring(2);
        }
        StringBuilder sb = new StringBuilder();
        int res = N % 3;
        int times = N / 3;
        if (res == 1 || res == 0) { // 剩余长度为4
            times--;
        }
        int start = 0;
        for (int i = 3; i < N && times >= 0; i += 3) {
            sb.append(number.substring(start, i));
            sb.append("-");
            times--;
            start = i;
            if (times == 0) {
                if (res == 1) {
                    sb.append(number.substring(i, i + 2))
                            .append("-")
                            .append(number.substring(i + 2));
                    break;
                } else {
                    sb.append(number.substring(i));
                }
            }
        }
        return sb.toString();
    }

}
