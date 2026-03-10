package july.race;

import java.util.*;

public class FoodRatings {

    public static void main(String[] args) {

        int module = (int)Math.pow(10,9) + 7;
        System.out.println(Math.abs("emgqdbo".hashCode())%5);
        /*
        String foods [] = new String[]{"kimchi","miso","sushi","moussaka","ramen","bulgogi"};
        String cuisines[] = new String[]{"korean","japanese","japanese","greek","japanese","korean"};
        int ratings[] = new int[]{9,12,8,15,14,7};
        Race243 obj = new Race243(foods, cuisines, ratings);
        System.out.println(obj.highestRated("korean"));
        System.out.println(obj.highestRated("japanese"));
        obj.changeRating("sushi", 16);
        System.out.println(obj.highestRated("japanese"));
        obj.changeRating("ramen", 16);
        System.out.println(obj.highestRated("japanese"));
        */

        /*
        String foods [] = new String[]{"emgqdbo","jmvfxjohq","qnvseohnoe","yhptazyko","ocqmvmwjq"};
        String cuisines[] = new String[]{"snaxol","snaxol","snaxol","fajbervsj","fajbervsj"};
        int ratings[] = new int[]{2,6,18,6,5};
        FoodRatings obj = new FoodRatings(foods, cuisines, ratings);
        obj.changeRating("qnvseohnoe", 11);
        System.out.println(obj.highestRated("fajbervsj"));
        obj.changeRating("emgqdbo", 3);
        obj.changeRating("jmvfxjohq", 9);
        obj.changeRating("emgqdbo", 14);
        System.out.println(obj.highestRated("fajbervsj"));
        System.out.println(obj.highestRated("snaxol"));
        */

        /*
        String foods[] = new String[]{"biihw"};
        String cuisines[] = new String[]{"okxsrcqn"};
        int ratings[] = new int[]{13};
        FoodRatings obj = new FoodRatings(foods, cuisines, ratings);
        obj.changeRating("biihw", 9);
        obj.changeRating("biihw", 6);

         */
    }

    Map<String, Map<String, Integer>> map = new HashMap<>();
    Map<String, PriorityQueue<Integer>> qmap = new HashMap<>();
    Map<String, String> folxmap = new HashMap<>();
    Map<String, Map<Integer, String>> scorefoo = new HashMap<>();

    public FoodRatings(String[] foods, String[] cuisines, int[] ratings) {
        for (int i = 0; i < cuisines.length; i++) {
            Map<String, Integer> fomap;
            PriorityQueue<Integer> q ;
            Map<Integer, String> scoremap;
            if (!map.containsKey(cuisines[i])) {
                fomap = new TreeMap<>();
                q = new PriorityQueue<>((a,b) -> b - a);
                scoremap = new TreeMap<>();
            } else {
                fomap = map.get(cuisines[i]);
                q = qmap.get(cuisines[i]);
                scoremap = scorefoo.get(cuisines[i]);
            }
            fomap.put(foods[i], ratings[i]);
            map.put(cuisines[i], fomap);
            q.add(ratings[i]);
            qmap.put(cuisines[i], q);
            folxmap.put(foods[i], cuisines[i]);
            scoremap.put(ratings[i], foods[i]);
            scorefoo.put(cuisines[i], scoremap);
        }

    }

    public void changeRating(String food, int newRating) {
        String lx = folxmap.get(food);
        map.get(lx).put(food, newRating);
        PriorityQueue<Integer> queue = qmap.get(lx);
        queue.clear();
        for (String k : map.get(lx).keySet()) {
            queue.add(map.get(lx).get(k));
        }
    }

    public String highestRated(String cuisine) {
        PriorityQueue<Integer> queue = qmap.get(cuisine);
        int score = queue.peek();
        Map<String, Integer> fomap = this.map.get(cuisine);
        for (String ans : fomap.keySet()) {
            if (fomap.get(ans) == score)
                return ans;
        }
        return "###";
    }
}