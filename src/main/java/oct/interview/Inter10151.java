package oct.interview;

import java.util.ArrayList;
import java.util.List;

public class Inter10151 {

    public String tictactoe(int[][] moves) {
        int i = 0;
        List<int[]> alist = new ArrayList<>();
        List<int[]> blist = new ArrayList<>();
        while (i < moves.length) {
            if (i % 2 == 0) {  // A的棋盘
                alist.add(moves[i]);
            } else {
                blist.add(moves[i]);
            }
            i++;
        }
        if (alist.size() + blist.size() < 3) {
            return "Pending";
        }
        return "";
    }


}
