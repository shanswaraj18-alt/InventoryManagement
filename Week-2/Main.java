import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Inventory inventory = new Inventory();
        OrderService orderService = new OrderService(inventory);
        FileStorage storage = new FileStorage();

        // Load previously saved data
        System.out.println("Loading saved data...");

        storage.loadProducts(inventory);
        storage.loadOrders(orderService);

        System.out.println("Data loading completed!");

        int choice;

        do {

            System.out.println("\n===== INVENTORY MANAGEMENT =====");
            System.out.println("1. Add Product");
            System.out.println("2. List Products");
            System.out.println("3. Increase Stock");
            System.out.println("4. Decrease Stock");
            System.out.println("5. Exit");
            System.out.println("6. Low Stock Alert");
            System.out.println("7. Place Customer Order");
            System.out.println("8. View Order History");
            System.out.println("9. Update Order Status");

            choice = readInt(sc, "Enter your choice: ");

            switch (choice) {

                case 1:

                    int id = readPositiveInt(sc, "Enter Product ID: ");

                    // Check duplicate product ID
                    if (inventory.findById(id) != null) {
                        System.out.println("Product ID already exists!");
                        break;
                    }

                    sc.nextLine();

                    String name;

                    do {
                        System.out.print("Enter Product Name: ");
                        name = sc.nextLine().trim();

                        if (name.isEmpty()) {
                            System.out.println("Product name cannot be empty!");
                        }

                    } while (name.isEmpty());

                    double price = readPositiveDouble(sc, "Enter Price: ");

                    int quantity = readPositiveInt(
                            sc, "Enter Stock Quantity: ");

                    Product p = new Product(id, name, price, quantity);

                    inventory.addProduct(p);

                    break;

                case 2:

                    inventory.listProducts();
                    break;

                case 3:
                    {
                    int increaseId = readPositiveInt(
                            sc, "Enter Product ID: ");

                    Product product1 = inventory.findById(increaseId);

                    if (product1 != null) {

                        int amount = readPositiveInt(
                                sc, "Enter quantity to increase: ");

                        product1.increaseStock(amount);

                    } else {
                        System.out.println("Product not found!");
                    }

                    break;}

                case 4:
                    {
                    int decreaseId = readPositiveInt(
                            sc, "Enter Product ID: ");

                    Product product2 = inventory.findById(decreaseId);

                    if (product2 != null) {

                        int amount = readPositiveInt(
                                sc, "Enter quantity to decrease: ");

                        product2.decreaseStock(amount);

                    } else {
                        System.out.println("Product not found!");
                    }

                    break;}

                case 5:

                    System.out.println("Exiting program...");
                    break;

                case 6:

                    int threshold = readInt(
                            sc, "Enter stock threshold: ");

                    if (threshold < 0) {
                        System.out.println(
                                "Threshold cannot be negative!");
                    } else {
                        inventory.lowStockAlert(threshold);
                    }

                    break;

                case 7:

                    List<OrderItem> items = new ArrayList<>();

                    int count = readPositiveInt(
                            sc, "Enter number of different products: ");

                    boolean validOrder = true;

                    for (int i = 1; i <= count; i++) {

                        System.out.println("\nProduct " + i);

                        int productId = readPositiveInt(
                                sc, "Enter Product ID: ");

                        int orderQuantity = readPositiveInt(
                                sc, "Enter Quantity: ");

                        Product selectedProduct =
                                inventory.findById(productId);

                        if (selectedProduct == null) {

                            System.out.println("Product not found!");
                            validOrder = false;
                            break;

                        } else {

                            OrderItem item = new OrderItem(
                                    productId,
                                    orderQuantity,
                                    selectedProduct.getPrice()
                            );

                            items.add(item);
                        }
                    }

                    if (validOrder) {
                        orderService.placeOrder(items);
                    }

                    break;

                case 8:

                    orderService.viewOrderHistory();
                    break;

                case 9: {
                 int orderId = readPositiveInt(sc, "Enter Order ID: ");

                 System.out.println("Select new status:");
                 System.out.println("1. PENDING");
                 System.out.println("2. COMPLETED");
                 System.out.println("3. CANCELLED");

                 int statusChoice = readInt(sc, "Enter status choice: ");
 
                switch (statusChoice) {
                  case 1:
                   orderService.updateOrderStatus(orderId, OrderStatus.PENDING);
                   break;

                 case 2:
                   orderService.updateOrderStatus(orderId, OrderStatus.COMPLETED);
                  break;

                 case 3:
                    orderService.cancelOrder(orderId);
                   break;

            default:
                System.out.println("Invalid status!");
       }
         break;
    }
            }
        } while (choice != 5);

        // Save all data before closing
        System.out.println("\nSaving data...");

        storage.saveProducts(inventory);
        storage.saveOrders(orderService);

        System.out.println("All data saved successfully!");
        System.out.println("Thank you!");

        sc.close();
    }

    // Read a valid integer
    public static int readInt(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            if (sc.hasNextInt()) {
                return sc.nextInt();
            }

            System.out.println(
                    "Invalid input! Please enter a valid integer.");

            sc.next();
        }
    }

    // Read a positive integer
    public static int readPositiveInt(
            Scanner sc, String message) {

        while (true) {

            int value = readInt(sc, message);

            if (value > 0) {
                return value;
            }

            System.out.println(
                    "Value must be greater than zero!");
        }
    }

    // Read a valid positive price
    public static double readPositiveDouble(
            Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            if (sc.hasNextDouble()) {

                double value = sc.nextDouble();

                if (Double.isFinite(value) && value > 0) {
                    return value;
                }

            } else {
                sc.next();
            }

            System.out.println(
                    "Enter a valid positive price!");
        }
    }
}
