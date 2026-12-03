public class Meal extends MenuItem {
    public Meal(String code, String name, double price, int stock) {
        super(code, name, price, stock);
    }

    public double computePrice(int qty) {
        return getPrice() * qty;
    }
}