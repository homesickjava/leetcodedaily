package june.segtree;

public class Rate3 {

    public static void main(String[] args) {
        Rate3 obj = new Rate3(10, 8, "dsuccxulnl");
        obj.query(2,4);
        obj.query(2,7);
        obj.query(1,2);
        obj.query(2,7);
        obj.query(1,1);
        obj.query(1,2);
        obj.query(1,3);
        obj.query(2,5);
    }

    String s;
    int N;
    int Q;
    char []arr;
    char []dualarr;
    int index;
    public Rate3(int N, int Q, String s) {
        this.s = s;
        this.N = N;
        this.Q = Q;
        arr = s.toCharArray();
        String ss = s+s;
        dualarr = ss.toCharArray();
        index = s.length();
    }

    public void query(int type, int times) {
        if (type == 2) {
            System.out.println(dualarr[index + times-1]);
        } else {
            index -= times;
        }
    }
}
