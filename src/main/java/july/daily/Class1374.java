package july.daily;

public class Class1374 {
    public String generateTheString(int n) {
        StringBuilder sb = new StringBuilder();
        if (n % 2 == 0) {
            return sb.append("a".repeat(n-1)).append("b").toString();
        } else {
            return sb.append("a".repeat(n)).toString();
        }
    }
}
