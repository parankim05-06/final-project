public class Drink extends MenuItem {
    public Drink(String code, String name, double price, int stock) {
        super(code, name, price, stock);
    }

    public double computePrice(int qty) {
        return getPrice() * qty;
    }
}