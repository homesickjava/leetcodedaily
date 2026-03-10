package oct;

import java.util.stream.Stream;

public class Class1662 {

    public static void main(String[] args) {
        String word1[] = new String[]{"jbboxe","yshcrtanrtlzyyp","vudsssnzuef","lde"};
        String word2[] = new String[]{"jbboxeyshcrtanrt","lzyypvudsssnzueflde"};
        System.out.println(arrayStringsAreEqual(word1, word2));
    }

    public static boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        Stream.of(word1).forEach(t->
                    sb1.append(t)
                );
        Stream.of(word2).forEach(t->
                sb2.append(t)
        );
        String s1 = sb1.toString();
        String s2 = sb2.toString();
        return s1.equals(s2);
    }


}
