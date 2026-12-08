import java.util.Scanner;

public class pl7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();
        String result = text.replace(" ", "_");
        System.out.println(result);
        scanner.close();
    }
}
