
import java.util.regex.*;

public class WordFinder {
    public static void main(String[] args) {
        String text = "Apple banana avocado berry apricot iphone samsung cherry crush lol kek амазонка a b c d e a1";
        char letter = 'A';

        try {
            Pattern pattern = Pattern.compile("\\b" + letter + "\\w*", Pattern.CASE_INSENSITIVE);
            Matcher matcher = pattern.matcher(text);

            while (matcher.find()) {
                System.out.println(matcher.group());
            }

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
