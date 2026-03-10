package sep;

public class Class670 {

    public static void main(String[] args) {
        System.out.println(maximumSwap(98368));
    }

    public static int maximumSwap(int num) {
        String s = String.valueOf(num);
        char arr[] = s.toCharArray();
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int minidx = 0;
        int maxidx = 0;
        int maxOriginIdx = 0;
        for (int i = 0; i < arr.length; i++) {
            if (min >= arr[i]) {
                minidx = i;
            }
            min = Math.min(arr[i], min);
            if (max <= arr[i]) {
                maxidx = i;
            }
            if (maxidx == maxOriginIdx) {
                maxOriginIdx++;
            }
            max = Math.max(max, arr[i]);
        }
        if (arr[minidx] != arr[maxidx] && minidx < maxidx) {
            swap(arr, minidx, maxidx);
        }
        return Integer.parseInt(String.valueOf(arr));
    }

    public static char[] swap(char arr[], int i, int j) {
        char c = arr[i];
        arr[i] = arr[j];
        arr[j] = c;
        return arr;
    }


}
