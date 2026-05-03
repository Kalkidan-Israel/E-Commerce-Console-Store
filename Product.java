public class Product {

    protected String name;   // protected
    protected double price;

    public Product() {   // implicit super()
        System.out.println("Product created");
    }

    public Product(String name, double price) {
        this.name = name;   // this keyword
        this.price = price;
    }

    public void display() {
        System.out.println(name + " - $" + price);
    }

    public final void fixedCategory() {  // final method
        System.out.println("E-commerce product");
    }

    public static void storeInfo() {   // static method
        System.out.println("Online Store");
    }
}