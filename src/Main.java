import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Product myProduct = new Product();

        System.out.println("=== Product Data Entry ===");

        System.out.print("Enter Product ID: ");
        myProduct.setId(scanner.nextInt());
        scanner.nextLine();

        System.out.print("Enter Product Name: ");
        myProduct.setProductName(scanner.nextLine());

        System.out.print("Enter Thumbnail Path: ");
        myProduct.setThumbnail(scanner.nextLine());

        System.out.print("Enter Price: ");
        myProduct.setPrice(scanner.nextDouble());

        System.out.print("Enter Quantity in Stock: ");
        myProduct.setQty(scanner.nextInt());
        scanner.nextLine();

        System.out.print("Enter Description: ");
        myProduct.setDescription(scanner.nextLine());


        myProduct.displayInfo();


        System.out.print("Enter the quantity you wish to order: ");
        int orderQty = scanner.nextInt();

        if (myProduct.checkAvailability(orderQty)) {
            double totalCost = myProduct.placeOrder(orderQty);
            System.out.println("Order Successful!");
            System.out.println("Total Amount Due: $" + totalCost);
            System.out.println("Updated Stock Remaining: " + myProduct.getQty());
        } else {
            System.out.println("Order Failed: Insufficient stock or invalid quantity.");
        }

    }
}