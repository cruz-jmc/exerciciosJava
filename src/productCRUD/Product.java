package productCRUD;
public class Product {

    private String name;
    private double price;
    private int quantity;

    public Product () {

    } // -> Default constructor

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity; // -> Overload constructor (is not being used)
    }

    public Product(String name, double price) {
        this.name = name;
        this.price = price; // -> Overload constructor (this is in using)
    }

// Below: Getters and Setters for privates abributes.

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() { // -> Quantity has just a get because de set settings are in methods below.
        return quantity;
    }
// Methods:
    public double totalValueInStock() {
        return price * quantity;
    }

    public void addproducts(int quantity) {
        this.quantity += quantity;
    }

    public void removeProducts(int quantity) {
        this.quantity -= quantity;
    }

    public String toString() {
        return name
                + ", $ "
                + String.format("%.2f", price)
                + ", "
                + quantity
                + " units, Total: $ "
                + String.format("%.2f", totalValueInStock());
    }

}