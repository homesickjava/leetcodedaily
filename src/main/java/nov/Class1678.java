package nov;

public class Class1678 {

    public static void main(String[] args) {
        System.out.println(interpret("(al)G(al)()()G"));
    }

    public static String interpret(String command) {
        return command.replaceAll("\\(\\)", "o")
                .replaceAll("\\(al\\)", "al");
    }

}
