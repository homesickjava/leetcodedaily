package jisuanzhihun;

import java.util.Arrays;
import java.util.Scanner;

public class CF0311 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int cnt = Integer.parseInt(scanner.nextLine());
        String pointarr[] = scanner.nextLine().split(" ");
        String speedarr[] = scanner.nextLine().split(" ");
        int point[] = new int[cnt];
        int speed[] = new int[cnt];
        Integer []id = new Integer[cnt];
        for (int i = 0; i < cnt; i++) {
            point[i] = Integer.parseInt(pointarr[i]);
            speed[i] = Integer.parseInt(speedarr[i]);
            id[i] = i;
        }
        Arrays.sort(id, (a, b) -> point[b] - point[a]);
//        int []local = new int[cnt][];


    }

    public static int backward(int point, int speed) {
        return point + speed;
    }

    public static int forward(int point, int speed) {
        return point - speed;
    }
}
