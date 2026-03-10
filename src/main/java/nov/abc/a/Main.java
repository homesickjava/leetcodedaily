package nov.abc.a;

import java.io.BufferedInputStream;
import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        Scanner sc = new Scanner(new BufferedInputStream(System.in));
        String s = sc.next();
        int k = s.indexOf("a") >= 0 ? s.lastIndexOf("a") + 1 : -1;
        System.out.println(k);
    }


}
