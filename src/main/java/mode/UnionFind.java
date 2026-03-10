package mode;

public class UnionFind {
    public int parent[];
    public int size[];

    public UnionFind(int n) {
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) { // 10000
            parent[i] = i;
        }
    }

    public int find(int i) {
        while ( i != parent[i]) {
            i = parent[i];
        }
        return i;
    }

    public void union(int num1, int num2) {
        int f1 = find(num1);
        int f2 = find(num2);
        if (f1 != f2) {
            if (size[f1] > size[f2]) {
                parent[f2] = f1;
            } else if (size[f1] < size[f2]){
                parent[f1] = f2;
            } else {
                parent[f2] = f1;
                size[f1]++;
            }
        }
    }
}
