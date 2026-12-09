import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Inventory inventory = new Inventory();

        int choice;

        do {

            System.out.println("\n===== INVENTORY MANAGEMENT =====");
            System.out.println("1. Add Product");
            System.out.println("2. List Products");
            System.out.println("3. Increase Stock");
            System.out.println("4. Decrease Stock");
            System.out.println("5. Exit");
            System.out.println("6.Low Stock Alert");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Stock Quantity: ");
                    int quantity = sc.nextInt();

                    Product p = new Product(
                        id, name, price, quantity
                    );

                    inventory.addProduct(p);
                    break;

                case 2:

                    inventory.listProducts();
                    break;

                case 3:

                    System.out.print("Enter Product ID: ");
                    int increaseId = sc.nextInt();

                    Product product1 =
                        inventory.findById(increaseId);

                    if (product1 != null) {

                        System.out.print(
                            "Enter quantity to increase: "
                        );

                        int amount = sc.nextInt();
                        product1.increaseStock(amount);

                    } else {
                        System.out.println("Product not found!");
                    }

                    break;

                case 4:

                    System.out.print("Enter Product ID: ");
                    int decreaseId = sc.nextInt();

                    Product product2 =
                        inventory.findById(decreaseId);

                    if (product2 != null) {

                        System.out.print(
                            "Enter quantity to decrease: "
                        );

                        int amount = sc.nextInt();
                        product2.decreaseStock(amount);

                    } else {
                        System.out.println("Product not found!");
                    }

                    break;

                case 5:

                    System.out.println("Exiting program...");
                    break;
                case 6:
                    System.out.println("Enter stock threshold: ");
                    int threshold=sc.nextInt();
                    inventory.lowStockAlert(threshold);
                    break;
                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
