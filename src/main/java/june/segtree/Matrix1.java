package june.segtree;

public class Matrix1 {

    public static void main(String[] args) {
        ListNode head = new ListNode(3);
    }

    public int[][] spiralMatrix(int m, int n, ListNode head) {
        int[][] ans = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                ans[i][j] = -2;
            }
        }
        int i = 0;
        ans[i] = l2r(n, head);
        int col = 0;
        int row = 0;
        int rowend = n - 1;
        int colend = m - 1;
        int rowstr = 0;
        int colstr = 0;
        while (row >= rowstr && col >= colstr && col <= colend &&  row <= rowend ) {
            if (col <= colend) {
                col++;
            } else {
                row++;
            }
            if (row==rowend && col==colend) {
                col--;
                colend--;
            }
            if (col==colstr && row == rowend) {
                row--;
                rowend--;
            }
            if (row == rowstr && col == colend) {
                row++;
                rowstr++;
            }
            if (row == rowstr && col == colstr) {
                col++;
                colstr++;
            }
            ans[row][col] = head.val;
            head = head.next;
        }
        return ans;
    }

    public int[] l2r(int n, ListNode head) {
        int []ans = new int[n];
        int i = 0;
        while (i<n) {
            ans[i] = head.val;
            i++;
            head = head.next;
        }
        return ans;
    }

    public int[] u2d(int m, ListNode head) {
        int []ans = new int[m];
        int i = 0;
        while (i < m){
            ans[i] = head.val;
            i++;
            head = head.next;
        }
        return ans;
    }
}


class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }