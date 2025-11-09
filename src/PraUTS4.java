import java.util.Scanner;

public class PraUTS4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input: ");
        String name = scanner.nextLine();

        System.out.println("\nOutput: \n");
        for (int i = 1; i <= name.length(); i++) { {
                System.out.println(name.substring(0, i).toUpperCase());
            }
        }

        scanner.close();
    }
}
