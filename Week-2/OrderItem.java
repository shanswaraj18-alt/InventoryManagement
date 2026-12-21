public class OrderItem {

    private int productId;
    private int quantity;
    private double priceAtPurchase;

    public OrderItem(int productId, int quantity,
                     double priceAtPurchase) {
        this.productId = productId;
        this.quantity = quantity;
        this.priceAtPurchase = priceAtPurchase;
    }

    public int getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPriceAtPurchase() {
        return priceAtPurchase;
    }
}
