package sep;

public class Class1025 {

    public static void main(String[] args) {
        System.out.println(divisorGame(3));
    }

    public static boolean divisorGame(int n) {
        int devisor = 0;
        int ans = 0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                devisor = i;
                ans = n / devisor;
                if (ans % 2 == 0) {
                    return true;
                }
            }
        }
        return false;
    }


}
