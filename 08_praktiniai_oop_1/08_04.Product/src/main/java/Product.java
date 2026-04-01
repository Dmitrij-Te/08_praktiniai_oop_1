import java.util.Locale;
public class Product {
    private double price;
    private int quantity;
    private String name;
    public Product(String initialName, double initialPrice, int initialQuantity){
        this.name = initialName;
        this.price = initialPrice;
        this.quantity = initialQuantity;
    }
    public void printProduct(){
        String result = String.format(Locale.US,"%s, price %.1f, %d pcs", this.name, this.price, this.quantity);
        System.out.println(result);
    }
}
