public abstract class MenuItem implements Discountable {
    private final String code;
    private final String name;
    private final double price;
    private int stock;

    public MenuItem(String code, String name, double price, int stock) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String getCode()  { return code; }
    public String getName()  { return name; }
    public double getPrice() { return price; }
    public int getStock()    { return stock; }

    public void reduceStock(int qty) { stock -= qty; }

    public abstract double computePrice(int qty);

    @Override
    public double applyDiscount(double amt) {
        return amt * 0.10;
    }

    public void displayInfo() {
        System.out.println(code + "  " + name + "  PHP " + price + "  Stock: " + stock);
    }
}