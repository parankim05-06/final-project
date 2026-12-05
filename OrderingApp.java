 import java.util.Scanner;

public class OrderingApp {
    static MenuItem[] items = new MenuItem[8];
    static Scanner sc = new Scanner(System.in);

    static void loadMenu() {
        items[0] = new Meal("M01", "Chicken Adobo", 60, 10);
        items[1] = new Meal("M02", "Fried Rice", 40, 15);
        items[2] = new Meal("M03", "Pancit Canton", 50, 10);
        items[3] = new Meal("M04", "Burger Steak", 65, 12);
        
        items[4] = new Drink("M05", "Iced Tea", 25, 20);
        items[5] = new Drink("M06", "Water", 15, 30);
        items[6] = new Drink("M07", "Coke", 30, 25);
        items[7] = new Drink("M08", "Mango Juice", 35, 20);
    }

    static int readInt(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static MenuItem findItem(String code) {
        for (MenuItem m : items) {
            if (m.getCode().equalsIgnoreCase(code)) return m;
        }
        return null;
    }

    static void viewMenu() {
        System.out.println("\nVIEW MENU");
        System.out.println("[1] Meals only  \n[2] Drinks only  \n[3] Show all");
        int choice = readInt("Choose category: ");
        if (choice < 1 || choice > 3) {
            System.out.println("Invalid choice.");
            return;
        }

        System.out.println();
        for (MenuItem m : items) {
            if (choice == 3
                    || (choice == 1 && m instanceof Meal)
                    || (choice == 2 && m instanceof Drink)) {
                m.displayInfo();
            }
        }
    }

    static void placeOrder() {
        System.out.println("\n[1] Student (10% discount)  \n[2] Regular");
        int type = readInt("Customer type: ");
        if (type != 1 && type != 2) {
            System.out.println("Invalid choice.");
            return;
        }
        boolean isStudent = (type == 1);

        double subtotal = 0, discount = 0, fixedDiscount = 0;

        while (true) {
            System.out.print("Enter item code (or DONE): ");
            String code = sc.nextLine().trim();
            if (code.equalsIgnoreCase("DONE")) break;

            MenuItem item = findItem(code);
            if (item == null) {
                System.out.println("Item code not found.");
                continue;
            }

            int qty = readInt("Quantity: ");
            if (qty <= 0 || qty > item.getStock()) {
                System.out.println("Invalid quantity or not enough stock.");
                continue;
            }

            item.reduceStock(qty);
            double line = item.computePrice(qty);
            subtotal += line;

            if (isStudent) {
                Discountable d = item;
                discount += d.applyDiscount(line);
            }
        }

        if (subtotal == 0) {
            System.out.println("No items ordered.");
            return;
        }

        if (subtotal >= 150) {
            fixedDiscount = (int) (subtotal / 150) * 20;
            System.out.println("\nPromo Applied: PHP 20.00 off for every PHP 150.00 purchase.");
        }

        System.out.println("\nRECEIPT");
        System.out.println("Customer: " + (isStudent ? "Student" : "Regular"));
        System.out.printf("Subtotal: PHP %.2f%n", subtotal);
        System.out.printf("Customer Discount: PHP %.2f%n", discount);
        System.out.printf("Promo Discount: PHP %.2f%n", fixedDiscount);
        System.out.printf("TOTAL: PHP %.2f%n", subtotal - discount - fixedDiscount);
    }

    public static void main(String[] args) {
        loadMenu();
        int choice;
        do {
            System.out.println("\n[1] View menu  \n[2] Place order  \n[0] Exit");
            choice = readInt("Choose: ");

            switch (choice) {
                case 1: viewMenu(); break;
                case 2: placeOrder(); break;
                case 0: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }
}