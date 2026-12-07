package foodapp;
public class Meal extends MenuItem {
    public Meal(String code, String name, double price, int stock) {
        super(code, name, price, stock);
    }

    @Override
    public double computePrice(int qty) {
        return getPrice() * qty;
    }

    @Override
    public void displayInfo() {
        System.out.print("Meal: ");
        super.displayInfo();
    }
}
