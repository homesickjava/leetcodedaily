package july.race;

import java.util.*;

public class Race243 {
    public static void main(String[] args) {
        String foods [] = new String[]{"pwdgjvphy","tiwlr","mqpdbl","jjhmgnxt","dmlymzufx"};
        String cuisines[] = new String[]{"dsyujtjljz","eluxblkt","dsyujtjljz","dsyujtjljz","eluxblkt"};
        int ratings[] = new int[]{15,10,5,16,18};
        Race243 obj = new Race243(foods, cuisines, ratings);
        System.out.println(obj.highestRated("dsyujtjljz"));
        System.out.println(obj.highestRated("eluxblkt"));
        obj.changeRating("dmlymzufx", 14);
        obj.changeRating("tiwlr", 11);
        System.out.println(obj.highestRated("eluxblkt"));
        obj.changeRating("tiwlr", 8);
        System.out.println(obj.highestRated("eluxblkt"));
        System.out.println(obj.highestRated("dsyujtjljz"));
        System.out.println(obj.highestRated("dsyujtjljz"));
        System.out.println(obj.highestRated("eluxblkt"));
    }

    public String[] foods;
    public String[] cuisines;
    public int[] ratings;
    public Map<String, Integer> map;

    public Race243(String[] foods, String[] cuisines, int[] ratings) {
        map = new HashMap<>();
        this.foods = foods;
        this.cuisines = cuisines;
        this.ratings = ratings;
        for (int i = 0; i < cuisines.length; i++) {
            if (!map.containsKey(cuisines[i])) {
                map.put(cuisines[i], ratings[i]);
            } else {
                map.put(cuisines[i], Math.max(map.get(cuisines[i]), ratings[i]));
            }
        }
    }

    public void changeRating(String food, int newRating) {
        for (int i = 0; i < food.length(); i++) {
            if (foods[i] == food) {
                ratings[i] = newRating;
                map.put(cuisines[i], Math.max(map.get(cuisines[i]), ratings[i]));
            }
        }
    }

    public String highestRated(String cuisine) {
        List<String> ans = new ArrayList<>();
        for (int i = 0; i < foods.length; i++) {
            if (cuisines[i] == cuisine) {
                if (map.get(cuisine) == ratings[i]) {
                    ans.add(foods[i]);
                }
            }
        }
        Collections.sort(ans);
        return ans.get(0);
    }

}
