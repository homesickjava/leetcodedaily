package lc2025.lc202507;

import java.util.ArrayList;
import java.util.List;

public class Class1948 {

    public static void main(String[] args) {

    }

    public static List<List<String>> deleteDuplicateFolder(List<List<String>> paths) {
        List<List<String>> res = new ArrayList<>();
        List<StringBuilder> pathlist =  new ArrayList<>();
        for (List<String> path : paths) {
            if (path.size() < 2) {
                StringBuilder sb = new StringBuilder();
                sb.append(path.get(0));
                pathlist.add(sb);
            } else {

            }
        }
        return null;
    }
}
