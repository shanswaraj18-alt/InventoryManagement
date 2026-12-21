public class Product{
    private int id;
    private String name;
    private double price;
    private int stockQuantity;

public Product(int id,String name,double price,int stockQuantity){
     this.id=id;
     this.name=name;
     this.price=price;
     this.stockQuantity=stockQuantity;
    }
    public void increaseStock(int amount) {
    if (amount > 0) {
        stockQuantity += amount;
        System.out.println("Stock increased successfully!");
    }
    else {
        System.out.println("Invalid amount!");
    } 
 }
 public void decreaseStock(int amount) {

    if (amount <= 0) {
        System.out.println("Invalid amount!");
    }
    else if (amount > stockQuantity) {
        System.out.println("Insufficient stock!");
    }
    else {
        stockQuantity -= amount;
        System.out.println("Stock decreased successfully!");
    }
}
public int getId() {
    return id;
}

public String getName() {
    return name;
}

public double getPrice() {
    return price;
}

public int getStockQuantity() {
    return stockQuantity;
}
}
 
