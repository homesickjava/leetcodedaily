package july.daily;

public class Class1184 {

    public static void main(String[] args) {
        int dist[] = new int[]{7,10,1,12,11,14,5,0};
        System.out.println(distanceBetweenBusStops(dist, 7, 2));
    }

    public static int distanceBetweenBusStops(int[] distance, int start, int destination) {
        int n = distance.length;
        int[] newdis = new int[n * 2];
        for (int i = 0; i < newdis.length; i++) {
            newdis[i] = distance[i % n];
        }
        int len = 0;
        for (int i = start; i < destination; i++) {
            len += newdis[i];
        }
        int len2 = 0;
        int i = destination;
        while (i % n != start) {
            len2 += newdis[i];
            i++;
        }
        return Math.min(len, len2);
    }
}
