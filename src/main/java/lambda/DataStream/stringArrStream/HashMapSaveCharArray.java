package lambda.DataStream.stringArrStream;

public class HashMapSaveCharArray {

    public static void main(String[] args) {

    }
/*
    public String oddString(String[] words) {
        Map<List<Integer>, List<String>> map = new HashMap<>();
        for (String s : words) {
            List<Integer> list = IntStream.range(1, s.length()).map(o -> s.charAt(o) - s.charAt(o - 1)).boxed().toList();
            map.computeIfAbsent(list,
                    t -> new ArrayList<>()
                    ).add(s);
        }

        for (List<String> list : map.values()) {
            if (list.size() == 1) {
                return map.get(list).get(0);
            }
        }
        return "";
    }
*/
}
