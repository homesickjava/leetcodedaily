package sep;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Race9112 {

    public static void main(String[] args) {
        System.out.println(new StringBuilder("kayaaa").reverse());
        System.out.println(partitionString("abacaba"));
    }

    public static int partitionString(String s) {
        int l = 0;
        int r = 0;
        char[] arr = s.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            while (r >= l && r < arr.length) {

            }
        }
        return 0;
    }


    public List<Integer> reverseList(List<Integer> inputList) {
        Collections.reverse(inputList);
        return new ArrayList<Integer>();
    }

}
