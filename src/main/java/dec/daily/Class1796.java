package dec.daily;

public class Class1796 {

    public static void main(String[] args) {
        System.out.println(secondHighest("dfa12321afd"));
    }

    public static int secondHighest(String s) {
        int max = -1, second = -1;
        char arr[] = s.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            if (Character.isDigit(arr[i])) {
                int v = Character.getNumericValue(arr[i]);
                if (v > max) {
                    second = max;
                    max = v;
                } else if (v < max && v > second) {
                    second = v;
                }
            }
        }
        return second;
    }

}
