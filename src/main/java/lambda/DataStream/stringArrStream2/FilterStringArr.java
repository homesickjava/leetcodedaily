package lambda.DataStream.stringArrStream2;

import java.util.stream.Stream;

/**
 * 过滤字符串数组中含有"w"字符的字符串
 */
public class FilterStringArr {

    public static void main(String[] args) {
        String []queries = {"word","note","ants","wood"};
        Stream.of(queries).filter( t ->
                t.indexOf("w") >= 0
        );
    }

}
