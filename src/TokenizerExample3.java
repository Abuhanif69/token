import java.util.StringTokenizer;

public class TokenizerExample3 {
    public static void main(String[] args) {
        String inputLine = "(2+5)/(10-1)";
        StringTokenizer tokenizer = new StringTokenizer(inputLine, "+=*/()", true);
        while (tokenizer.hasMoreTokens())
            System.out.println(tokenizer.nextToken());
    }
}
