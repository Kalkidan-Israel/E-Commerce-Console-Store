public class Electronics extends Product {   // extends keyword

    protected String brand;

    public Electronics(String name, double price, String brand) {
        super(name, price);   // super()
        this.brand = brand;
    }

    @Override   // method overriding
    public void display() {
        super.display();   // super keyword
        System.out.println("Brand: " + brand);
    }

    public static void storeInfo() {   // method hiding
        System.out.println("Electronics Store");
    }
}