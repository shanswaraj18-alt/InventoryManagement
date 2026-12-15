import java.io.*;
import java.util.*;

public class FileStorage {

    private static final String PRODUCT_FILE = "products.txt";
    private static final String ORDER_FILE = "orders.txt";

    // Save products
    public void saveProducts(Inventory inventory) {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(PRODUCT_FILE))) {

            for (Product p : inventory.getProducts()) {

                writer.write(
                    p.getId() + "," +
                    p.getName() + "," +
                    p.getPrice() + "," +
                    p.getStockQuantity()
                );

                writer.newLine();
            }

            System.out.println("Products saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving products: " + e.getMessage());
        }
    }

    // Load products
    public void loadProducts(Inventory inventory) {

        File file = new File(PRODUCT_FILE);

        if (!file.exists()) {
            System.out.println("No previous product file found.");
            return;
        }

        try (BufferedReader reader =
                new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 4) {
                    System.out.println("Skipping invalid product record.");
                    continue;
                }

                try {
                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    double price = Double.parseDouble(data[2]);
                    int stock = Integer.parseInt(data[3]);

                    inventory.addProduct(
                        new Product(id, name, price, stock)
                    );

                } catch (NumberFormatException e) {
                    System.out.println("Skipping corrupted product record.");
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading products: " + e.getMessage());
        }
    }

    // Save orders
    public void saveOrders(OrderService service) {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(ORDER_FILE))) {

            for (Order order : service.getOrders()) {

                for (OrderItem item : order.getItems()) {

                    writer.write(
                        order.getOrderId() + "," +
                        order.getStatus().name() + "," +
                        item.getProductId() + "," +
                        item.getQuantity() + "," +
                        item.getPriceAtPurchase()
                    );

                    writer.newLine();
                }
            }

            System.out.println("Orders saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving orders: " + e.getMessage());
        }
    }

    // Load orders
    public void loadOrders(OrderService service) {

        File file = new File(ORDER_FILE);

        if (!file.exists()) {
            System.out.println("No previous order file found.");
            return;
        }

        Map<Integer, List<OrderItem>> orderItems =
                new LinkedHashMap<>();

        Map<Integer, OrderStatus> orderStatuses =
                new LinkedHashMap<>();

        try (BufferedReader reader =
                new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 5) {
                    System.out.println("Skipping invalid order record.");
                    continue;
                }

                try {
                    int orderId = Integer.parseInt(data[0]);
                    OrderStatus status =
                            OrderStatus.valueOf(data[1]);

                    int productId = Integer.parseInt(data[2]);
                    int quantity = Integer.parseInt(data[3]);
                    double price = Double.parseDouble(data[4]);

                    if (quantity <= 0 || price < 0) {
                        continue;
                    }

                    OrderItem item = new OrderItem(
                        productId, quantity, price
                    );

                    orderItems.computeIfAbsent(
                        orderId, k -> new ArrayList<>()
                    ).add(item);

                    orderStatuses.put(orderId, status);

                } catch (IllegalArgumentException e) {
                    System.out.println("Skipping corrupted order record.");
                }
            }

            for (Integer id : orderItems.keySet()) {

                Order order = new Order(
                    id, orderItems.get(id)
                );

                order.setStatus(orderStatuses.get(id));

                service.addLoadedOrder(order);
            }

            System.out.println("Orders loaded successfully!");

        } catch (IOException e) {
            System.out.println("Error loading orders: " + e.getMessage());
        }
    }
}
