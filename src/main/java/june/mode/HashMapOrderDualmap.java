package june.mode;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

public class HashMapOrderDualmap extends HashMap<Integer, TreeSet<Integer>> {

    Map<Integer, Integer> map = new HashMap<>();

    public void change(int index, int number) {
        if (map.keySet().contains(index)) {
            get(map.get(index)).remove(index);
        }
        map.put(index, number);
        computeIfAbsent(number,
                t -> new TreeSet<>()
        ).add(index);
    }

    public int find(int number) {
        return (get(number) == null || get(number).size()==0) ?
                -1 :
                get(number).first();
    }
}
