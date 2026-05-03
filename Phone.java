public class Phone extends Electronics {

    private final int storage;

    public Phone(String name, double price, String brand, int storage) {
        super(name, price, brand);
        this.storage = storage;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Storage: " + storage + "GB");
    }
}