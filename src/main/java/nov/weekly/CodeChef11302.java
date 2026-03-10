package nov.weekly;

import java.util.Scanner;

public class CodeChef11302 {


    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner scn = new Scanner(System.in);
        int t = scn.nextInt();
        while( t-- > 0 ) {
            int A = scn.nextInt();
            int B = scn.nextInt();
            int C = scn.nextInt();
            int max = Math.max(A, B);
            max = Math.max(max, C);
            boolean f = false;
            for (int i = 0; i <= max; i++) {
                if ((A ^ i) + (B ^ i) == (C ^ i)) {
                    System.out.println("YES");
                    f = true;
                    break;
                }
            }
            if (!f)
                System.out.println("NO");
        }
    }


}
