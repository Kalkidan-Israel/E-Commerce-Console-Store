public class Clothing extends Product {

    private final String size;

    public Clothing(String name, double price, String size) {
        super(name, price);
        this.size = size;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Size: " + size);
    }

    public String getSize() {
        return size;
    }
}