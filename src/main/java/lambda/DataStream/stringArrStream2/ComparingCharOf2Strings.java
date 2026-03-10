package lambda.DataStream.stringArrStream2;

public class ComparingCharOf2Strings {

    public static void main(String[] args) {

    }
/*
    public List<String> twoEditWords(String[] queries, String[] dictionary) {
        return Stream.of(queries).filter( t ->
                Stream.of(dictionary).anyMatch(u ->
                                IntStream.range(0, t.length()).filter(v ->
                                            u.charAt(v) != t.charAt(v)
                                        ).count() < 3
                        )
                ).toList();
    }
*/
}
