package dec.daily;

public class Class1945 {

    public static void main(String[] args) {
        System.out.println(getLucky("zbax", 2));
    }

    public static int getLucky(String s, int k) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append((int)(s.charAt(i) - 'a' + 1));
        }
        int ans = 0;
        for (int i = 0; i < k; i++) {
            int sum = 0;
            for (int j = 0; j < sb.length(); j++) {
                sum += Integer.parseInt(String.valueOf(sb.charAt(j)));
            }
            sb.delete(0, sb.length());
            sb.append(sum);
            ans = sum;
        }
        return ans;
    }

}
