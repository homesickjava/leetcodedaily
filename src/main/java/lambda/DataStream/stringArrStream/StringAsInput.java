package lambda.DataStream.stringArrStream;

import java.util.stream.IntStream;

public class StringAsInput {

    /**
     * 取字符串s="wzy"中[1, s.length())的长度的子字符串作为输入
     * @param args
     */
    public static void main(String[] args) {
        String s = "wzy";
        IntStream range = IntStream.range(1, s.length());
    }

}
