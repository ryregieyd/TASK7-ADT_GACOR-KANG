import java.util.Scanner;

public class PraUTS3 {
    
public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    double sum = 0;
    double largest = Double.MIN_VALUE;
    double smallest = Double.MAX_VALUE;
    int count = 0;
    char choice;

    do {
        System.err.print("Enter a Number: ");
        double num = scanner.nextDouble();

        sum += num ;
        count++;

        if (num > largest) largest = num;
        if (num < smallest) smallest = num;

        System.out.print("Do you want enter another number? (y/n): ");
        choice = scanner.next().charAt(0);
    } while (choice == 'y' || choice == 'Y');

    double average = sum / count;

    System.out.println("\n=== Results ===");
        System.out.println("Largest Number: " + largest);
        System.out.println("Lowest Number: " + smallest);
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
          scanner.close();
    }
}
