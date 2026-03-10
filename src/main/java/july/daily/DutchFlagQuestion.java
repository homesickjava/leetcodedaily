package july.daily;

import javax.swing.plaf.PanelUI;

public class DutchFlagQuestion {

    public static void main(String[] args) {
        int arr[] = new int[]{3,4,3,0,7,4,5,1,6};
        int ans[] = netherlandsFlag(arr, 0, arr.length - 1);
        for (int i : ans)
            System.out.println(i);
    }

    public static int[] netherlandsFlag(int arr[], int L, int R) {
        if (L > R) {
            return new int[]{-1, -1};
        }
        if (L == R) {
            return new int[]{L, R};
        }
        int less = L - 1;
        int more = R;
        int index = L;
        while (index < more) {
            if (arr[index] == arr[R]) {
                index++;
            } else if (arr[index] < arr[R]) {
                swap(arr, index++, ++less);
            } else {
                swap(arr, index, --more);
            }
        }
        swap(arr, more, R);
        return new int[]{less + 1, more};
    }

    public static void swap(int arr[], int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main2(String[] args) {
        int arr[] = new int[]{3,4,3,0,7,4,5,1,6};
        int target = 4;
        int leftIdx = -1;
        int rightIdx = arr.length;
        for (int i = 0; i < arr.length; i++) {
            if (i + 1 == rightIdx) {
                break;
            }
            int temp = arr[i];
            if (arr[i] < target) {
                int li = ++leftIdx;
                arr[i] = arr[li];
                arr[li] = temp;
            } else if (arr[i] > target) {
                int ri = --rightIdx;
                arr[i] = arr[ri];
                arr[ri] = temp;
                i--;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }


}
