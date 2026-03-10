package oct;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Class901 {


    public static void main(String[] args) {
        Class901 stock = new Class901();
        System.out.println(stock.next(100));
        System.out.println(stock.next(80));
        System.out.println(stock.next(60));
        System.out.println(stock.next(70));
        System.out.println(stock.next(60));
        System.out.println(stock.next(75));
        System.out.println(stock.next(85));
    }

    List<Integer> list = null;

    public Class901() {
        list = new ArrayList<>();
    }

    public int next(int price) {
        if (list.size() == 0) {
            list.add(price);
            return 1;
        }
        int ans = 1;
        for (int i = list.size() - 1; i >= 0; i--) {
            if (list.get(i) <= price) {
                ans++;
            } else {
                list.add(price);
                return ans;
            }
        }
        list.add(price);
        return ans;
    }

}
