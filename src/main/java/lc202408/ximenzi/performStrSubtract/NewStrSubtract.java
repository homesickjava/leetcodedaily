package lc202408.ximenzi.performStrSubtract;

public class NewStrSubtract {

    public static String sub(String raw, int start, int end) {
        int N = raw.length();
        if (raw == null || raw == "" || start == end) return "";
        if (start < 0) start = N - 1 - Math.abs(start);
        if (end < 0) end = N - 1 - Math.abs(end);
        start = Math.max(start, 0); end = Math.max(end, 0);
        start = Math.min(start, N - 1); end = Math.min(end, N - 1);
        start = Math.min(start, end);
        end = Math.max(start, end);
        return raw.substring(start, end);
    }
}