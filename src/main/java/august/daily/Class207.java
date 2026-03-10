package august.daily;


public class Class207 {

    public static void main(String[] args) {
        int [][]pre = new int[][]{{1,4},{2,4},{3,1},{3,2}};
        System.out.println(canFinish(5, pre));
    }

    static int[] parent;
    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        if (prerequisites.length == 0 || prerequisites == null)
            return true;
        parent = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            parent[i] = i;
        }
        for (int []arr : prerequisites) {
            parent[arr[0]] = arr[1];
        }
        for (int []arr : prerequisites) {
            int i = find(arr[0]);
            if (i == -1) {
                return false;
            }
        }
        return true;
    }

    public static int find(int num) {
        if (num != parent[num]) {
            if (num == parent[parent[num]]) {
                return -1;
            } else {
                num = find(parent[num]);
            }
        }
        return num;
    }

}

