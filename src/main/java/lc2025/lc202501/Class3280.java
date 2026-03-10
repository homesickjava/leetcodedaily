package lc2025.lc202501;

public class Class3280 {

    public static void main(String[] args) {
        System.out.println(convertDateToBinary("2080-02-29"));
    }

    public static String convertDateToBinary(String date) {
        String[] arr = date.split("-");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            String str = arr[i];
            Integer istr = Integer.parseInt(str);
            String bi = Integer.toBinaryString(istr);
            sb.append(bi).append("-");
        }
        return sb.subSequence(0, sb.length() - 1).toString();
    }
}
