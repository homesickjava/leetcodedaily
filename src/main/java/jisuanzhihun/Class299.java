package jisuanzhihun;

public class Class299 {

    public static void main(String[] args) {
        System.out.println(getHint("1807", "7810"));
    }

    public static String getHint(String secret, String guess) {
        char[] arr1 = secret.toCharArray();
        char[] arr2 = guess.toCharArray();
        int[] cnt1 = new int[10], cnt2 = new int[10];
        int A  = 0, B = 0;
        for (int i = 0; i < arr1.length; i++) {
            cnt1[arr1[i] - '0']++;
            cnt2[arr2[i] - '0']++;
            if (arr1[i] == arr2[i]) A++;
        }
        for (int i = 0; i <= 9; i++) {
            if (cnt1[i] > 0)
                B += Math.min(cnt1[i], cnt2[i]);
        }
        return A+"A"+(B - A)+"B";
    }
}
