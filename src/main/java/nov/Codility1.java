package nov;

public class Codility1 {

    public static void main(String[] args) {
        int arr[] = new int[]{0,0,0};
        System.out.println(solution2(arr, 1));
    }

    public static int solution(int N) {
        // write your code in Java SE 8
        String s = Integer.toBinaryString(N);
        int max = 0;
        int count = 0;
        int start = s.indexOf("1");
        int end = s.lastIndexOf("1");
        for(int i = start; i <= end; i++) {
            if(s.charAt(i) == 0) {
                count++;
            } else {
                max = Math.max(max, count);
                count = 0;
            }
        }
        return max;
    }

    public static int[] solution2(int[] A, int K) {
        // write your code in Java SE 8
        int n = A.length;
        int []dualA = new int[n * 2];
        for(int i = 0; i < 2 * n; i++) {
            dualA[i] = A[i % n];
        }
        int []res = new int[n];
        for(int i = K; i < K + n; i++) {
            res[i - K] = dualA[i];
        }
        return res;
    }

}
