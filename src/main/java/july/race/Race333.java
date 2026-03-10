package july.race;

public class Race333{

    public static void main(String[] args) {
        int nums[] = new int[]{1, 2,-1};
        System.out.println(closestMeetingNode(nums, 0, 2));
    }

    public static int closestMeetingNode(int[] edges, int node1, int node2) {
        if (node1 == node2) {
            return node1;
        }
        if (edges[node1] == node2 && edges[node2] == node1) {
            return node2;
        }
        while (edges[node1] != node2) {
            node1 = edges[node1];
        }
        if (node1 == -1) {
            for (int i = 0; i < edges.length; i++) {
                if (edges[i] == edges[node1] && i != node1) {
                    return edges[node1];
                }
            }
        } else {
            return node1;
        }
        return -1;
    }



}
