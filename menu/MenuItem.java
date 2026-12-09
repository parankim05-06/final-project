
package menu;

import rules.Discountable;

public abstract class MenuItem implements Discountable {
    private String code;
    private String name;
    private double price;
    private int stock;

    public MenuItem(String code, String name, double price, int stock) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String getCode()  {
        return code;
    }
    public String getName()  {
         return name;
    }
    public double getPrice() {
         return price;
    }
    public int getStock()    {
         return stock;
    }

    public void reduceStock(int qty) {
        if (qty > 0 && qty <= stock) {
            stock -= qty;
        }
    }

    public abstract double computePrice(int qty);

    public double applyDiscount(double amt) {
        return amt * 0.10;
    }

    public void displayInfo() {
        System.out.printf("%-4s %-32s PHP %6.2f  Stock: %d%n", code, name, price, stock);
    }
}