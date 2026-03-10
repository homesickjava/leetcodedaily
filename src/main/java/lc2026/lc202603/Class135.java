package lc2026.lc202603;

import java.util.*;

public class Class135 {

    public static void main(String[] args) {
        int ratings[] = new int[]{1,2,3,5,4,6,2,1,4,3,2,1};
        System.out.println(candy(ratings));
    }

    public static int candy(int[] ratings) {
        int N  = ratings.length;
        int arr[] = new int[N];
        Arrays.fill(arr,1);
        for (int i = 0; i + 1 < N; i++) {
            if (ratings[i + 1] > ratings[i]) {
                arr[i + 1] = arr[i] + 1;
            }
        }
        for (int i = N - 1; i - 1 >= 0; i--) {
            if (ratings[i - 1] > ratings[i]) {
                arr[i - 1] = Math.max(arr[i - 1], arr[i] + 1);
            }
        }
        int sum = 0;
        for (int v : arr) {
            sum += v;
        }
        return sum;
    }

}
