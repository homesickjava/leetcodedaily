package dec.daily;


import java.util.Arrays;

public class Class1687 {

    public static void main(String[] args) {
        int [][]boxex = new int[][]{{2,4},{2,5},{3,1},{3,2},{3,7},{3,1},{4,4},{1,3},{5,2}};
        System.out.println(boxDelivering2(boxex, 5, 5, 7));
    }

    public static int boxDelivering(int[][] boxes, int portsCount, int maxBoxes, int maxWeight) {
        int boxNum = 1, boxWeight = boxes[0][1], portNum = 1, lastPort = boxes[0][0];
        int ans = 0;
        for (int i = 1; i < boxes.length; i++) {
            if (boxNum <= maxBoxes && boxWeight <= maxWeight) {
                while (i < boxes.length && boxNum <= maxBoxes - 1 && boxWeight <= maxWeight - boxes[i][1]) {
                    boxNum++;
                    boxWeight += boxes[i][1];
                    portNum = portNum == 0
                                ? 1
                                : boxes[i][0] != lastPort
                                        ? portNum + 1
                                        : portNum;
                    lastPort = boxes[i][0];
                    i++;
                }
                ans += portNum + 1;
            }
            i--;
            boxNum = 0;
            boxWeight = 0;
            portNum = 0;
        }
        return ans;
    }

    public static int boxDelivering2(int[][] boxes, int portsCount, int maxBoxes, int maxWeight) {
        return process(boxes, portsCount, maxBoxes, maxWeight, 0, 0, boxes[0][0]);
    }

    public static int process(int[][] boxes, int portsCount, int maxBoxes, int maxWeight, int portNum, int i, int lastPort) {
        if (i == boxes.length) {
            return portNum + 1;
        }
        int boxNum = 0, boxWeight = 0;
        int times2 = Integer.MAX_VALUE, k2 = -1;
        int k = i;
        while (boxNum <= maxBoxes && boxWeight <= maxWeight && k < boxes.length) {
            //第一种情况，所有的不同港口的都要：
            boxNum++;
            boxWeight += boxes[k][1];
            if (portNum == 0) portNum = 1;
            else {
                if (lastPort != boxes[k][0]) {
                    //第一种情况，所有的不同港口的都要：
                    portNum++;
                    //第二种情况，只要相同码头的，不同的码头分两批
                    times2 = times2 == Integer.MAX_VALUE ? 2 : times2;
                    k2 = k2 == -1 ? k : k2;
                }
            }
            lastPort = boxes[k][0];
            k++;
        }
        k--;
        portNum = portNum == 1 ? portNum : portNum - 1;
        int times1 = portNum + 1 +
                process(boxes, portsCount, maxBoxes, maxWeight, 0, k, boxes[k - 1][0]);
        if (times2 == Integer.MAX_VALUE) return times1;
        else {
            times2 = 2 + process(boxes, portsCount, maxBoxes, maxWeight, 0, k2, boxes[k2 - 1][0]);
            return Math.min(times1, times2);
        }
    }
}
