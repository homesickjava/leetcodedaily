package july.daily;

public class Class593 {


    public static void main(String[] args) {
        int []p1 = new int[]{0,0};
        int []p2 = new int[]{0,1};
        int []p3 = new int[]{1,2};
        int []p4 = new int[]{0,0};
        System.out.println(validSquare(p1, p2, p3, p4));
    }

    public static boolean validSquare(int[] p1, int[] p2, int[] p3, int[] p4) {

        int bian3_x_1 = (int)(Math.pow(Math.abs(p1[0]-p2[0]), 2) + (Math.pow(Math.abs(p1[1]-p2[1]), 2)));
        int bian3_x_2 = (int)(Math.pow(Math.abs(p3[0]-p2[0]), 2) + (Math.pow(Math.abs(p3[1]-p2[1]), 2)));
        int bian3_x_3 = (int)(Math.pow(Math.abs(p1[0]-p4[0]), 2) + (Math.pow(Math.abs(p1[1]-p4[1]), 2)));
        int bian3_x_4 = (int)(Math.pow(Math.abs(p3[0]-p4[0]), 2) + (Math.pow(Math.abs(p3[1]-p4[1]), 2)));
        int bian3_y = (int)(Math.pow(Math.abs(p3[0]-p1[0]), 2) + (Math.pow(Math.abs(p3[1]-p1[1]), 2)));
        int bian3_y2 = (int)(Math.pow(Math.abs(p2[0]-p4[0]), 2) + (Math.pow(Math.abs(p2[1]-p4[1]), 2)));
        if (bian3_x_1 == 0 || bian3_x_2 == 0) {
            return false;
        }
        if ((bian3_x_1 == bian3_x_2) && (bian3_x_1 == bian3_x_3) && (bian3_x_3 == bian3_x_4) &&
                bian3_y == bian3_x_1 + bian3_x_2 && bian3_y == bian3_y2 && bian3_x_1 == bian3_x_2) {
            return true;
        }

        int bian4_x_1 = (int)(Math.pow(Math.abs(p1[0]-p3[0]), 2) + (Math.pow(Math.abs(p1[1]-p3[1]), 2)));
        int bian4_x_2 = (int)(Math.pow(Math.abs(p3[0]-p2[0]), 2) + (Math.pow(Math.abs(p3[1]-p2[1]), 2)));
        int bian4_x_3 = (int)(Math.pow(Math.abs(p4[0]-p2[0]), 2) + (Math.pow(Math.abs(p4[1]-p2[1]), 2)));
        int bian4_x_4 = (int)(Math.pow(Math.abs(p4[0]-p1[0]), 2) + (Math.pow(Math.abs(p4[1]-p1[1]), 2)));
        int bian4_y = (int)(Math.pow(Math.abs(p2[0]-p1[0]), 2) + (Math.pow(Math.abs(p2[1]-p1[1]), 2)));
        int bian4_y2 = (int)(Math.pow(Math.abs(p3[0]-p4[0]), 2) + (Math.pow(Math.abs(p3[1]-p4[1]), 2)));
        if (bian4_x_1 == 0 || bian4_x_2 == 0) {
            return false;
        }
        if ( (bian4_x_1 == bian4_x_2) && (bian4_x_2 == bian4_x_3) && (bian4_x_3 == bian4_x_4) &&
                bian4_y == bian4_x_1 + bian4_x_2 && bian4_y == bian4_y2 && bian4_x_1 == bian4_x_2) {
            return true;
        }


        int bian5_x_1 = (int)(Math.pow(Math.abs(p1[0]-p2[0]), 2) + (Math.pow(Math.abs(p1[1]-p2[1]), 2)));
        int bian5_x_2 = (int)(Math.pow(Math.abs(p3[0]-p1[0]), 2) + (Math.pow(Math.abs(p3[1]-p1[1]), 2)));
        int bian5_x_3 = (int)(Math.pow(Math.abs(p2[0]-p4[0]), 2) + (Math.pow(Math.abs(p2[1]-p4[1]), 2)));
        int bian5_x_4 = (int)(Math.pow(Math.abs(p3[0]-p4[0]), 2) + (Math.pow(Math.abs(p3[1]-p4[1]), 2)));
        int bian5_y = (int)(Math.pow(Math.abs(p2[0]-p3[0]), 2) + (Math.pow(Math.abs(p2[1]-p3[1]), 2)));
        int bian5_y2 = (int)(Math.pow(Math.abs(p1[0]-p4[0]), 2) + (Math.pow(Math.abs(p1[1]-p4[1]), 2)));
        if (bian5_x_1 == 0 || bian5_x_2 == 0) {
            return false;
        }
        if ((bian5_x_1 == bian5_x_2) && (bian5_x_2 == bian5_x_3) && (bian5_x_3 == bian5_x_4) &&
                bian5_y == bian5_x_1 + bian5_x_2 && bian5_y == bian5_y2 && bian5_x_1 == bian5_x_2) {
            return true;
        }
        return false;
    }


    public static boolean validSquare2(int[] p1, int[] p2, int[] p3, int[] p4) {
        return false;
    }

}


class Node {
    Point p1;
    Point p2;
    Point p3;
    Point p4;
    int bian;
    int xiebian;

}

class Point {
    int x;
    int y;
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

