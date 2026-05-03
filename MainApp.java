public class MainApp {

    public static void main(final String[] args) {

        // Multilevel inheritance
        Phone p = new Phone("iPhone", 1000, "Apple", 128);
        p.display();

        System.out.println("------------");

        // Hierarchical inheritance
        Clothing c = new Clothing("T-Shirt", 20, "M");
        c.display();

        System.out.println("------------");

        // Static method (method hiding)
        Product.storeInfo();
        Electronics.storeInfo();

        System.out.println("------------");

        // Final class
        Discount d = new Discount();
        d.show();
    }
}