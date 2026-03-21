package lc2026.lc202603;

public class Class1009 {

    public static void main(String[] args) {
        System.out.println(bitwiseComplement(5));
    }

    public static int bitwiseComplement(int n) {
        String biS = Integer.toBinaryString(n);
        char[] arr = new char[biS.length()];
        for (int i = 0; i < biS.length(); i++) {
            arr[i] = biS.charAt(i) == '0' ? '1' : '0';
        }
        String rev = new String(arr);
        return Integer.parseInt(rev, 2);
    }

}
