package Methods;

class Product {
    private String name;
    private double price;

    // Constructor
    private Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // Factory Method
    public static Product getProduct(String name, double price) {
        return new Product(name, price);
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // To display product details
    public void display() {
        System.out.println("Product Name: " + name);
        System.out.println("Product Price: " + price);
    }
}
