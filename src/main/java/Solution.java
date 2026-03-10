import java.io.*;

import static java.util.stream.Collectors.joining;


class Result {

    /*
     * Complete the 'fizzBuzz' function below.
     *
     * The function accepts INTEGER n as parameter.
     */

    public static void fizzBuzz(int n) {
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));
        try {
            if(n < 3) {
                writer.write("NONE");
                writer.flush();
                writer.close();
                return;
            }
            for(int i = 1; i <= n; i++) {
                if(i % 3 == 0 && i % 5 == 0) {
                    writer.append("FizzBuzz");
                    writer.newLine();
                } else if(i % 3 == 0) {
                    writer.append("Fizz");
                    writer.newLine();
                } else if(i % 5 == 0) {
                    writer.append("Buzz");
                    writer.newLine();
                } else {
                    writer.append(Integer.toString(i));
                    writer.newLine();
                }
            }
            writer.flush();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try{
                writer.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }


}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        Result.fizzBuzz(n);

        bufferedReader.close();
    }
}