 import java.util.Scanner;

public class OrderingApp {
    static MenuItem[] items = new MenuItem[4];
    static Scanner sc = new Scanner(System.in);

    static void loadMenu() {
        items[0] = new Meal("M01", "Chicken Adobo", 60, 10);
        items[1] = new Meal("M02", "Fried Rice", 40, 15);
        items[2] = new Drink("D01", "Iced Tea", 25, 20);
        items[3] = new Drink("D02", "Water", 15, 30);
    }

    static void viewMenu() {
        // menu meaal
        System.out.println("\n--- VIEW MENU ---");
        System.out.println("[1] Meals Only");
        System.out.println("[2] Drinks Only");
        System.out.println("[3] Show All");
        int choice = readInt("Choose category: ");

        System.out.println("\n");
        for (MenuItem m : items) {
            if (m == null) continue;

            if (choice == 1 && m instanceof Meal) {
                m.displayInfo();
            } else if (choice == 2 && m instanceof Drink) {
                m.displayInfo();
            } else if (choice == 3) {
                m.displayInfo();
            }
        }
        
        if (choice < 1 || choice > 3) {
            System.out.println("Invalid choice.");
        }
    }

    static MenuItem findItem(String code) {
        for (MenuItem m : items) {
            if (m.getCode().equalsIgnoreCase(code)) return m;
        }
        return null;
    }

    static int readInt(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static void placeOrder() {
        System.out.println("[1] Student (10% discount)  \n[2] Regular");
        int type = readInt("Customer type: ");
        if (type != 1 && type != 2) {
            System.out.println("Invalid choice.");
            return;
        }
        boolean isStudent = (type == 1);

        double subtotal = 0, discount = 0;
        
        // fix discount ni bai
        double fixedDiscount = 0; 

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

        // logic 
        if (subtotal >= 150) { 
            fixedDiscount = 20.00; 
            System.out.println("\n** Promo Applied: PHP 20.00 Fixed Discount **");
        }

        System.out.println("\n----- RECEIPT -----");
        System.out.println("Customer: " + (isStudent ? "Student" : "Regular"));
        System.out.printf("Subtotal: PHP %.2f%n", subtotal);
        
         
        if (discount > 0) {
            System.out.printf("Student Discount: -PHP %.2f%n", discount);
        }
        
        
        if (fixedDiscount > 0) {
            System.out.printf("Fixed Promo Discount: -PHP %.2f%n", fixedDiscount);
        }

        
        double finalTotal = subtotal - discount - fixedDiscount;
        System.out.printf("TOTAL:    PHP %.2f%n", finalTotal);
    }

    public static void main(String[] args) {
        loadMenu();
        int choice;
        do {
            System.out.println("\n[1] View menu  \n[2] Place order  \n[0] Exit");
            choice = readInt("Choose: ");

            switch (choice) {
                case 1 -> viewMenu();
                case 2 -> placeOrder();
                case 0 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }
}