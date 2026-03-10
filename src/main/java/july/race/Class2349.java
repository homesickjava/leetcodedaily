package july.race;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.TreeSet;

class NumberContainers extends HashMap<Integer, TreeSet<Integer>> {

     public static void main(String[] args) {
         NumberContainers obj = new NumberContainers();
         obj.change(75, 40);
         System.out.println(obj.find(14));
         System.out.println(obj.find(41));
         System.out.println(obj.find(40));
         obj.change(27,40);
         obj.change(22,14);
         obj.change(85,14);
         obj.change(22,40);
         obj.change(18,34);
//         obj.change(2, 10);
//         obj.change(3, 10);
//         obj.change(5, 10);
         System.out.println(obj.find(10));
         System.out.println(obj.find(40));
         System.out.println(obj.find(30));
     }

     Map<Integer, Integer> map = new HashMap<>();
    public NumberContainers() {

    }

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
