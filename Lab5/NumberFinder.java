
import java.util.regex.*;

public class NumberFinder {
    public static void main(String[] args) {
        String text = "The price is 19.99 and discount is 5 dollars, code 123 , password 121212.121212 12т12 12.";

        try {
            Pattern pattern = Pattern.compile("\\d+\\.?\\d+");
            Matcher matcher = pattern.matcher(text);

            while (matcher.find()) {
                System.out.println(matcher.group());
            }

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}