package july.daily;

import java.io.*;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.*;

class StockPrice extends HashMap<Integer, TreeSet<Integer>> {

    public static void main(String[] args) throws IOException, ClassNotFoundException, IllegalAccessException, InstantiationException, NoSuchMethodException, InvocationTargetException {
        BufferedReader br1 = new BufferedReader(new FileReader(new File("E:\\workspace\\algorithum\\algorithum\\src\\main\\java\\july\\daily\\update.txt")));
        StockPrice sp = new StockPrice();
        String s1;
        Class clazz = Class.forName("july.daily.StockPrice");
        StockPrice obj = (StockPrice)clazz.newInstance();
        Method updateMethod = clazz.getDeclaredMethod("update");
        while ((s1=br1.readLine())!=null) {
            String params[] = s1.split("#");
            for (String s : params) {
                String ss[] = s.split(",");
                int param1 = Integer.parseInt(ss[0]);
                int param2 = Integer.parseInt(ss[1]);
                updateMethod.invoke(param1, param2);
            }
        }
        sp.update(1,10);
        sp.update(2,5);
        System.out.println(sp.current());
        System.out.println(sp.maximum());
        sp.update(1,3);
        System.out.println(sp.maximum());
        sp.update(4, 2);
        System.out.println(sp.maximum());
        System.out.println(sp.current());

    }

    //map : [时间, 价格] (历史值)
    Map<Integer,Integer> map = new HashMap<>();
    //set : 所有的股票价格(价格从高到低排序) (当前最高值)
    TreeSet<Integer> set = new TreeSet<>((a, b) -> b - a);
    int currentTime = -1;
    public StockPrice() {

    }

    //自己[价格, [时间集合]]
    public void update(int timestamp, int price) {
        currentTime = Math.max(currentTime, timestamp);
        if (map.containsKey(timestamp)) {
            int old = map.get(timestamp);
            if (get(old).size()<2) {
                set.remove(old);
            }
        }
        set.add(price);
        map.put(timestamp, price);
        computeIfAbsent(price,
                t -> new TreeSet<>()
                ).add(timestamp);
    }

    public int current() {
        return map.get(currentTime);
    }

    public int maximum() {
        return set.first();
    }

    public int minimum() {
        return set.last();
    }

}
