import java.util.StringTokenizer;

public class TokenizerExample2 {
    public static void main(String[] args) {
        String inputLine = "Hi there, do you like Java? I do; very much.";
        StringTokenizer tokenizer = new StringTokenizer(inputLine, ",.?;:! \t\r\n");
        while (tokenizer.hasMoreTokens())
            System.out.println(tokenizer.nextToken());
    }
}
