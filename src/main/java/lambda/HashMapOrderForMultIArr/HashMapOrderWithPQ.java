package lambda.HashMapOrderForMultIArr;

import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;

/**
 * HashMap存入数据之后对数据进行排序
 * 不用finalMap排序的方式
 */
public class HashMapOrderWithPQ {

    public static void main(String[] args) {

    }

    /**
     * 如果views[a] > views[b], 则 id 的值为ids[a], 否则为 ids[b]
     * 如果views[a] == views[b], 则 id的值取 ids[a]和ids[b]中较小的那个
     * @param creators
     * @param ids
     * @param views
     * @return
     */
    public static List<List<String>> mostPopularCreator(String[] creators, String[] ids, int[] views) {
        HashMap<String, PriorityQueue<Integer>> map = new HashMap<>();
        for (int i = 0; i < creators.length; i++) {
            map.computeIfAbsent(creators[i] , t -> new PriorityQueue<Integer>(
                    (o, p) -> views[o] == views[p] ?
                                   ids[o].compareTo(ids[p]) : views[o] - views[p] )).offer(i);
        }
        return null;
    }
}
