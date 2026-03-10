package oct;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Race10292 {
/*
    public List<String> twoEditWords(String[] queries, String[] dictionary) {
        return Stream.of(queries)
                .filter(t -> Stream.of(dictionary).anyMatch(
                        u -> IntStream.range(0, u.length()).filter(v -> t.charAt(v) != u.charAt(v)).count() < 3))
                .toList();
    }

    public List<String> twoEditWords2(String[] queries, String[] dictionary) {
        return Stream.of(queries).filter(
                t -> Stream.of(dictionary).anyMatch(u -> IntStream.range(0, u.length()).filter(v -> t.charAt(v) != u.charAt(v)).count() < 3)
        ).toList();
    }

    public List<String> twoEditWords3(String[] queries, String[] dictionary) {
        return Stream.of(queries).filter( t ->
                Stream.of(dictionary).anyMatch( u ->
                        IntStream.range(0, u.length()).filter( v ->
                                u.charAt(v) != t.charAt(v)
                        ).count() < 3
                )
        ).toList();
    }
*/
}

