package sep;

import java.util.Arrays;

public class Class1619 {

    public static void main(String[] args) {
        int arr[] = new int[]{6,0,7,0,7,5,7,8,3,4,0,7,8,1,6,8,1,1,2,4,8,1,9,5,4,3,8,5,10,8,6,6,1,0,6,10,8,2,3,4};
        System.out.println(trimMean2(arr));
    }

    public static double trimMean(int[] arr) {
        int n = arr.length;
        Arrays.sort(arr);
        int partialSum = 0;
        for (int i = n / 20; i < 19 * n / 20; i++) {
            partialSum += arr[i];
        }
        return partialSum / (n * 0.9);
    }

    public static double trimMean2(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        int sum = 0;
        for (int i = n / 20; i < 19*n/20 ; i++) {
            sum += arr[i];
        }
        return sum / (n * 0.9);
    }


}
