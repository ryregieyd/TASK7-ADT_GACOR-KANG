import java.util.Scanner;

public class PraUTS5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter Buyer Name: ");
        String name = scanner.nextLine();

        final double PRICEPERITEM = 20000;
        System.out.print("Enter total quantity: ");
        int quantity = scanner.nextInt();

        int discountSteps = quantity / 10;
        double discount = discountSteps * 0.05;

        if (discount > 0.50) {
            discount = 0.50;
        }

            double totalPrice = quantity * PRICEPERITEM;
            double discountAmount = totalPrice * discount;
            double finalPrice = totalPrice - discountAmount;
            
            System.out.println("\n---Nota---");
            System.out.println("Name: " + name);
            System.out.println("Quantitiy " + quantity) ;
            System.out.println("Price Per Item: Rp" + PRICEPERITEM);
            System.out.println("Discount: " + (discount * 100) + "%");
            System.out.println("Total Before Discount: Rp" + totalPrice);
            System.out.println("Discount amount: Rp" + discountAmount);
            System.out.println("FInal total: Rp" + finalPrice);

    scanner.close();
    }
}
