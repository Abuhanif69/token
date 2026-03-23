import java.util.Scanner;
import java.util.StringTokenizer;
import java.io.IOException;

public class TokenizerExample1 {
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a line of numbers: ");
        String inputLine = input.nextLine();
        StringTokenizer tokenizer = new StringTokenizer(inputLine);
        int count = tokenizer.countTokens();
        double sum = 0;
        while (tokenizer.hasMoreTokens()) {
            sum += Double.parseDouble((tokenizer.nextToken()));

        }

        System.out.println("\nThe average = " + sum / count);
    }

}
