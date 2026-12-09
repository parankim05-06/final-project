 package logic;
    package app;

    import java.util.Scanner;
    import menu.MenuItem;
    import menu.Meal;
    import menu.Desserts;
    import rules.Discountable;

    public class OrderingApp {
        static MenuItem[] items = new MenuItem[8];
        static Scanner sc = new Scanner(System.in);

        static void loadMenu() {
            items[0] = new Meal("M01", "Chicken Adobo with Iced Tea", 80, 50);
            items[1] = new Meal("M02", "Fried Rice with Water", 60, 50);
            items[2] = new Meal("M03", "Pancit Canton with Mango Juice", 70, 50);
            items[3] = new Meal("M04", "Burger Steak with Coke", 80, 50);
            items[4] = new Desserts("D05", "Mango Pudding", 50, 50);
            items[5] = new Desserts("D06", "Tiramisu", 30, 50);
            items[6] = new Desserts("D07", "Chocolate Cake", 25, 50);
            items[7] = new Desserts("D08", "Creme Brulee", 45, 50);
        }

        static int readInt(String prompt) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                return -1;
            }
        }
        static int readChoice(String prompt, int min, int max) {
        int value = readInt(prompt);
         while (value < min || value > max) {
           System.out.println("Invalid choice.");
         value = readInt(prompt);
        }
        return value;
    }

        static MenuItem findItem(String code) {
            for (MenuItem m : items) {
                if (m.getCode().equalsIgnoreCase(code)) return m;
            }
            return null;
        }

        static void viewMenu() {
            System.out.println("\nVIEW MENU");
            System.out.println("[1] Meals only  \n[2] Desserts only  \n[3] Show all");
            int choice = readChoice("Choose category: ", 1, 3);

            System.out.println();
            for (MenuItem m : items) {
                if (choice == 3
                        || (choice == 1 && m instanceof Meal)
                        || (choice == 2 && m instanceof Desserts)) {
                    m.displayInfo();
                }
            }
        }

        static void placeOrder() {
            System.out.println("\n[1] Student (10% discount)  \n[2] Regular");
            int type = readChoice("Customer type: ", 1, 2);
            boolean isStudent = (type == 1);

            double subtotal = 0, discount = 0, fixedDiscount = 0;
            
            
            String[] orderedCodes = new String[50];
            int[] orderedQtys = new int[50];
            int orderCount = 0;

            while (true) {
                 
                System.out.print("Enter item code (or DONE/CANCEL): ");
                String code = sc.nextLine().trim();
                
                if (code.equalsIgnoreCase("DONE")) break;

                 
                if (code.equalsIgnoreCase("CANCEL")) {
                    System.out.print("enter code you want to cancel: ");
                    String cancelCode = sc.nextLine().trim();
                    
                    boolean found = false;
                    for (int i = 0; i < orderCount; i++) {
                        if (orderedCodes[i].equalsIgnoreCase(cancelCode)) {
                            MenuItem itemToCancel = findItem(cancelCode);
                            
                            itemToCancel.reduceStock(-orderedQtys[i]); //  
                            
                            double lineToCancel = itemToCancel.computePrice(orderedQtys[i]);
                            subtotal -= lineToCancel;  
                            
                            if (isStudent) {
                                discount -= itemToCancel.applyDiscount(lineToCancel);
                            }
                            
                            
                            for (int j = i; j < orderCount - 1; j++) {
                                orderedCodes[j] = orderedCodes[j + 1];
                                orderedQtys[j] = orderedQtys[j + 1];
                            }
                            orderCount--;
                            
                            System.out.println("Cancelled: " + orderedQtys[i] + "x " + itemToCancel.getName());
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Item not found in your order.");
                    }
                    continue;
                }
                 

                MenuItem item = findItem(code);
                if (item == null) {
                    System.out.println("Item code not found.");
                    continue;
                }

                if (item.getStock() == 0) {
                  System.out.println("Out of stock.");
                  continue;
      }

                 int qty = readInt("Quantity: ");
                 while (qty <= 0 || qty > item.getStock()) {
                  System.out.println("Invalid quantity or not enough stock.");
                qty = readInt("Quantity: ");
                }

                item.reduceStock(qty);
                double line = item.computePrice(qty);
                subtotal += line;
                
                 
                orderedCodes[orderCount] = code;
                orderedQtys[orderCount] = qty;
                orderCount++;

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