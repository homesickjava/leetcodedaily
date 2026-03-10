package sep;

public class Race10021 {

    public static void main(String[] args) {
        System.out.println(minimizeXor(1, 12));
    }

    public static int minimizeXor(int num1, int num2) {
        String s2 = Integer.toBinaryString(num2);
        int bitcount2 = 0;
        for (int i = 0; i < s2.length(); i++) {
            if (s2.charAt(i) == '1') {
                bitcount2++;
            }
        }
        String s1 = Integer.toBinaryString(num1);
        StringBuilder s1sb = new StringBuilder(s1);
        int bitcount1 = 0;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) == '1') {
                bitcount1++;
            }
        }
        if (s1.length() < s2.length()) {
            s1 = "0".repeat(s2.length() - s1.length()) + s1;
        }
        if (bitcount1 == bitcount2) {
            return num1;
        } else if (bitcount1 > bitcount2) {
            StringBuilder sb = new StringBuilder();
            int count = 0;
            for (int i = 0; i < s1.length(); i++) {
                if (s1.charAt(i) == '1') {
                    if (count < bitcount2) {
                        sb.append('1');
                        count++;
                    } else {
                        sb.append('0');
                    }
                } else {
                    sb.append('0');
                }
            }
            return Integer.parseInt(sb.toString());
        } else {
            StringBuilder sb = new StringBuilder(s1);
            int idx = 0;
            while (bitcount1 < bitcount2) {

            }
            int binaryint = Integer.parseInt(sb.toString());
            int b = 0, m, k = 0;
            while (binaryint != 0) {
                m = binaryint % 10;//取余
                binaryint /= 10;//比如1111，得到111
                b += m * Math.pow(2, k++);
            }
            return b;
        }
    }


}
