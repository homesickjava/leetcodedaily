package july.daily;


import java.util.*;

public class Class899 {

    public static void main(String[] args) {
        System.out.println(orderlyQueue("baaca", 1));
    }

    public static String orderlyQueue(String s, int k) {
        if (s == null || s.length() == 0 || k == 0) {
            return s;
        }
        int n = s.length();
        if (k == 1) {
            StringBuilder sb = new StringBuilder(s);
            String smallest = s;
            for (int i = 1; i < n; i++) {
                char c = sb.charAt(0);
                sb.deleteCharAt(0);
                sb.append(c);
                if (sb.toString().compareTo(smallest) < 0)
                    smallest = sb.toString();
            }
            return smallest;
        } else {
            char arr[] = s.toCharArray();
            Arrays.sort(arr);
            return String.valueOf(arr);
        }
    }

    public static void swap(char arr[], int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }




    public static String orderlyQueue2(String s, int k) {
        char arr[] = s.toCharArray();
        int n = arr.length;
        char ans[] = new char[n];
        int max = arr[0];
        ans[0] = arr[0];
        StringBuilder sb = new StringBuilder();
        int index = 1;
        int count = 0;
        while (count < n) {
            while (index < k) {
                if (max <= arr[index]) {
                    sb.append(arr[index]);
                    ans[index] = (char) max;
                } else {
                    ans[index] = arr[index];
                }
                max = Math.max(arr[index], max);
                index++;
            }
        }
        return s;
    }


}
