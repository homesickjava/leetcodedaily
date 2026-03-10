package jisuanzhihun;

public class Exam1Point3 {

    public static void main(String[] args) {
        double[] arr = new double[]{1.5, -12.3,3.2, -5.5, 23.2, 3.2, -1.4, -12.2, 34.2, 5.4, -7.8, 1.1, -4.9};
        int N = arr.length;
        int []ans = new int[2];
        double sum = 0.0d;
        double max = 0.0d;
        for (int i = 0; i < N; i++) {
            for (int j = i; j < N; j++) {
                sum += arr[j];
                if (sum >= max) {
                    max = sum;
                    ans[0] = i;
                    ans[1] = j;
                }
            }
            sum = 0.0d;
        }
        for (int k : ans)
            System.out.println(k);
    }


}
