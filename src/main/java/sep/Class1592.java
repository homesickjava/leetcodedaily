package sep;

public class Class1592 {

    public static void main(String[] args) {
        System.out.println(reorderSpaces(" hello"));
    }

    public static String reorderSpaces(String text) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ') {
                count++;
            }
        }
        String arr[] = text.trim().split("\\s+");
        int n = arr.length;
        int k = n == 1 ? count : count / (n - 1);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arr.length - 1; i++) {
            sb.append(arr[i]).append(" ".repeat(k));
        }
        sb.append(arr[arr.length - 1]);
        int remain = n == 1 ? count : count % (n - 1);
        if (remain > 0)
            sb.append(" ".repeat(remain));
        return sb.toString();
    }

}
