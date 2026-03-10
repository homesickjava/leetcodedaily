package nov.weekly;

import java.util.Arrays;

public class Class1701 {

    public static void main(String[] args) {
        int [][]box = new int[][]{{5,10},{2,5},{4,7},{3,9}};
        System.out.println(maximumUnits(box, 10));
    }

    public static int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes, (a, b) ->
                b[1] == a[1] ? b[0] - a[0] : b[1] - a[1]
        );
        int sum = 0;
        int ans = 0;
        for (int arr[] : boxTypes) {
            if (arr[0] >= truckSize) return arr[1] * truckSize;
            if (sum + arr[0] >= truckSize) {
                int count = arr[0] - (sum + arr[0] - truckSize);
                sum += count;
                ans += arr[1] * count;
                return ans;
            } else {
                sum += arr[0];
                ans += arr[0] * arr[1];
            }
        }
        return ans;
    }


}
