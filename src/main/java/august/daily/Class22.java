package august.daily;

import java.util.ArrayList;
import java.util.List;

public class Class22 {

    public static void main(String[] args) {
        Class22 obj = new Class22();
        List<String> ans = obj.generateParenthesis(3);
    }

    public List<String> generateParenthesis(int n) {
        char arr[] = new char[n * 2];
        List<String> list = new ArrayList<>();
        process(arr, 0, '(', 1, list);
        return list;
    }

    public String process(char arr[], int i, char c, int j, List<String> list) {
        if (i < arr.length) {
            arr[i] = c;
        }
        if (i == arr.length - 1) {
            if (j == 0) {
                return String.valueOf(arr);
            }
        }
        if (i < arr.length) {
            if (j > 0) {
                list.add(process(arr, ++i, ')', --j, list));
                list.add(process(arr, ++i, '(', ++j, list));
            } else if (j == 0) {
                list.add(process(arr, ++i, '(', ++j, list));
            }
        }
        return String.valueOf(arr);
    }

}
