package june.segtree;

public class Rate1 {

    public static void main(String[] args) {
        System.out.println(getTime(100));
    }

    public static String getTime(int k) {
        int H = k / 60;
        int M = k % 60;
        StringBuilder sb = new StringBuilder();
        if (H == 0) {
            sb.append("21");
        }
        else {
            sb.append(H + 21);
        }
        sb.append(":");
        if (M > 9) {
            sb.append(M);
        } else {
            sb.append("0").append(M);
        }
        return sb.toString();
    }
}
