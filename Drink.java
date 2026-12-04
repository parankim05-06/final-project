public class Drink extends MenuItem {
    public Drink(String code, String name, double price, int stock) {
        super(code, name, price, stock);
    }

    @Override
    public double computePrice(int qty) {
        return getPrice() * qty;
    }

    @Override
    public void displayInfo() {
        System.out.print("Drink: ");
        super.displayInfo();
    }
}
