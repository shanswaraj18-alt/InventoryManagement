import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderService {

    private Inventory inventory;
    private List<Order> orders = new ArrayList<>();
    private int nextOrderId = 1;

    // Constructor
    public OrderService(Inventory inventory) {
        this.inventory = inventory;
    }

    // Place customer order
    public Order placeOrder(List<OrderItem> items) {

        if (items == null || items.isEmpty()) {
            System.out.println("Order cannot be empty!");
            return null;
        }

        // Check total quantity required for each product
        Map<Product, Integer> requiredStock = new HashMap<>();

        for (OrderItem item : items) {

            if (item == null || item.getQuantity() <= 0) {
                System.out.println("Invalid order quantity!");
                return null;
            }

            Product product = inventory.findById(item.getProductId());

            if (product == null) {
                System.out.println("Product not found: "
                        + item.getProductId());
                return null;
            }

            int total = requiredStock.getOrDefault(product, 0)
                    + item.getQuantity();

            requiredStock.put(product, total);

            // Check stock availability
            if (total > product.getStockQuantity()) {
                System.out.println("Insufficient stock for: "
                        + product.getName());
                System.out.println("Order rejected!");
                return null;
            }
        }

        // Reduce stock only after all items pass validation
        for (Map.Entry<Product, Integer> entry
                : requiredStock.entrySet()) {

            entry.getKey().decreaseStock(entry.getValue());
        }

        // Create and save order
        Order order = new Order(nextOrderId++, items);

        orders.add(order);

        System.out.println("Order placed successfully!");
        System.out.println("Order ID: " + order.getOrderId());

        return order;
    }

    // Display order history
    public void viewOrderHistory() {
        if (orders.isEmpty()) {
            System.out.println("No orders available!");
            return;
        }
        for (Order order : orders) {
            System.out.println("Order ID: "
                    + order.getOrderId());
            System.out.println("Status: "
                    + order.getStatus());
            System.out.println("Items:");
            for (OrderItem item : order.getItems()) {
                System.out.println(
                    "Product ID: " + item.getProductId()
                    + ", Quantity: " + item.getQuantity()
                    + ", Price: " + item.getPriceAtPurchase()
                );
            }
            System.out.println("----------------------");
        }
    }
    public List<Order> getOrders(){
        return orders;
    }
    public void addLoadedOrder(Order order){
        orders.add(order);
        if(order.getOrderId()>=nextOrderId){
            nextOrderId=order.getOrderId()+1;
        }
    }
    public void updateOrderStatus(int orderId, OrderStatus newStatus) {

    for (Order order : orders) {

        if (order.getOrderId() == orderId) {

            order.setStatus(newStatus);

            System.out.println("Order status updated successfully!");
            System.out.println("New Status: " + newStatus);

            return;
        }
    }

    System.out.println("Order not found!");
}
// Cancel a pending order and restore stock
public void cancelOrder(int orderId) {
    Order targetOrder = null;
    // Find the order
    for (Order order : orders) {
        if (order.getOrderId() == orderId) {
            targetOrder = order;
            break;
        }
    }
    if (targetOrder == null) {
        System.out.println("Order not found!");
        return;
    }
    // Only pending orders can be cancelled
    if (targetOrder.getStatus() != OrderStatus.PENDING) {
        System.out.println("Only pending orders can be cancelled!");
        return;
    }
    // Validate all products before restoring stock
    Map<Product, Integer> stockToRestore = new HashMap<>();
    for (OrderItem item : targetOrder.getItems()) {
        Product product = inventory.findById(item.getProductId());
        if (product == null) {
            System.out.println("Product not found: "
                    + item.getProductId());
            System.out.println("Cancellation failed!");
            return;
        }
        stockToRestore.put(
                product,
                stockToRestore.getOrDefault(product, 0)
                        + item.getQuantity()
        );
    }
    // Restore stock
    for (Map.Entry<Product, Integer> entry
            : stockToRestore.entrySet()) {
        entry.getKey().increaseStock(entry.getValue());
    }
    // Update order status
    targetOrder.setStatus(OrderStatus.CANCELLED);
    System.out.println("Order cancelled successfully!");
    System.out.println("Stock restored successfully!");
}
}
