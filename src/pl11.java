import java.util.Scanner;

public class pl11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine().trim();

        if (text.isEmpty()) {
            System.out.println();
        } else {
            String[] words = text.split("\\s+");
            StringBuilder result = new StringBuilder();

            for (int i = 0; i < words.length; i++) {
                String word = words[i];
                String titleWord = Character.toUpperCase(word.charAt(0)) + word.substring(1).toLowerCase();
                if (i > 0) {
                    result.append(" ");
                }
                result.append(titleWord);
            }

            System.out.println(result.toString());
        }

        scanner.close();
    }
}
