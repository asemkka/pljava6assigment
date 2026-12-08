import java.util.Scanner;

public class pl4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine().trim();

        if (text.isEmpty()) {
            System.out.println("Words = 0");
        } else {
            String[] words = text.split("\\s+");
            System.out.println("Words = " + words.length);
        }

        scanner.close();
    }
}