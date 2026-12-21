import java.util.ArrayList;
import java.util.List;

public class Inventory {

    private List<Product> products = new ArrayList<>();

    // Add product
    public void addProduct(Product product) {
        if(product==null){
            System.out.println("Invalid Product!");
            return;
        }
        //check for duplicate id
        if(findById(product.getId())!=null){
            System.out.println("Product ID already exists!");
            return;
        }
        products.add(product);
        System.out.println("Product added successfully!");
    }

    // Search product by ID
    public Product findById(int id) {

        for (Product p : products) {
            if (p.getId() == id) {
                return p;
            }
        }

        return null;
    }

    // Display all products
    public void listProducts() {

        if (products.isEmpty()) {
            System.out.println("No products available!");
            return;
        }

        for (Product p : products) {

            System.out.println("ID: " + p.getId());
            System.out.println("Name: " + p.getName());
            System.out.println("Price: " +
                String.format("%.2f", p.getPrice()));
            System.out.println("Stock: " + p.getStockQuantity());

            System.out.println("----------------------");
        }
    }
    public void lowStockAlert(int threshold) {

    for (Product p : products) {

        if (p.getStockQuantity() < threshold) {

            System.out.println(
                p.getName() + " has low stock: "
                + p.getStockQuantity()
            );

        }
    }
 }
 public List<Product> getProducts(){
    return products;
 }
}
