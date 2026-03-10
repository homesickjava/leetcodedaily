package mode.array;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Array2List {

    public static void main(String[] args) {
        int arr[] = new int[]{1,2,3,4};
        List<Integer> list = Arrays.stream(arr).boxed().collect(Collectors.toList());
        System.out.println(list.size());
    }
}
