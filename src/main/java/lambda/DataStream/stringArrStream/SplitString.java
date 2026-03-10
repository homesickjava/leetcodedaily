package lambda.DataStream.stringArrStream;

import java.util.stream.IntStream;

public class SplitString {

    public static void main(String[] args) {
        String s = "wzy";
        IntStream intStream = IntStream.range(1, s.length()).map(o -> s.charAt(o) - s.charAt(o - 1));
    }

}
