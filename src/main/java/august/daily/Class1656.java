package august.daily;

import java.util.ArrayList;
import java.util.List;

class OrderedStream {

     public static void main(String[] args) {
         OrderedStream orderedStream = new OrderedStream(5);
         System.out.println(orderedStream.insert(3,"ccc"));
         System.out.println(orderedStream.insert(1,"aaa"));
         System.out.println(orderedStream.insert(2, "bbb"));
         System.out.println(orderedStream.insert(5,"eee"));
         System.out.println(orderedStream.insert(4,"ddd"));
     }

    int ptr;
    String []arr;

    public OrderedStream(int n) {
        ptr = 1;
        arr = new String[n];
    }

    public List<String> insert(int idKey, String value) {
        List<String> ans = new ArrayList<>();
        arr[idKey] = value;
        if (ptr < idKey) {
            while (arr[ptr] != null) {
                ++ptr;
            }
            return ans;
        } else if (ptr == idKey) {
            for (int i = ptr; i <= idKey; i++) {
                ans.add(arr[i]);
            }
            ptr++;
        }
        return ans;
    }

}
