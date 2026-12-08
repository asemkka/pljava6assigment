import java.util.Scanner;

public class pl10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine().trim();
        String longest = "";

        if (!text.isEmpty()) {
            String[] words = text.split("\\s+");
            for (String word : words) {
                if (word.length() > longest.length()) {
                    longest = word;
                }
            }
        }

        System.out.println(longest);
        scanner.close();
    }
}