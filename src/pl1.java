import java.util.Scanner;

public class pl1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();
        String lowercaseText = text.toLowerCase();
        System.out.println(lowercaseText);
        scanner.close();
    }
}
