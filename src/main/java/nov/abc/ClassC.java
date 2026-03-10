package nov.abc;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ClassC {

    public static void main(String[] args) {
        System.out.println(getK_1thSequance(5, "3,2,1"));
    }

    public static String getK_1thSequance(int n, String Kth) {
        int []arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i + 1;
        }
        Arrays.sort(arr);
        List<String> list = new ArrayList<>();

        String s = Integer.toBinaryString(n);
        System.out.println(s);
        return null;
    }


}
