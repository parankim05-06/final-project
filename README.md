# Food Ordering System

A menu-driven Java console application for a school canteen. The user views the menu, orders items by code, and gets a receipt with the subtotal, discounts and total. Stock goes down with every order.

Final project for IT-OOPROG21.

## Members

Muñoz, James\
Paran, Kimberly L

## Course, year and Section

Bachelor of Science in Information Technology, 2E

## Features

- Sample menu of 8 items stored in an array at startup (4 meals and 4 desserts).
- Menu that repeats until the user chooses Exit.
- **View menu** by category (Meals only, Desserts only, Show all) with prices and remaining stock.
- **Place order**: choose Student or Regular, then add items by code and quantity until you type `DONE`.
- **Stock update**: stock of each ordered item goes down and shows the new value when the menu is viewed again.
- **Student discount**: 10% off the order for students.
- **Promo**: PHP 20.00 off for every PHP 150.00 of subtotal.
- **Receipt** with customer type, subtotal, customer discount, promo discount and total.
- **Input validation**: wrong menu numbers, letters instead of numbers, unknown item codes, and quantities above the remaining stock show a message instead of crashing.
- **Cancel**: order cancellation, voids orders that the customer wish to cancel.

Not included (not required): database, file saving, GUI, login.

## Menu items

| Code | Name | Category | Price (PHP) | Starting stock |
|---|---|---|---|---|
| M01 | Chicken Adobo with Iced Tea | Meal | 80.00 | 50 |
| M02 | Fried Rice with Water | Meal | 60.00 | 50 |
| M03 | Pancit Canton with Mango Juice | Meal | 70.00 | 50 |
| M04 | Burger Steak with Coke | Meal | 80.00 | 50 |
| D05 | Mango Pudding | Dessert | 50.00 | 50 |
| D06 | Tiramisu | Dessert | 30.00 | 50 |
| D07 | Chocolate Cake | Dessert | 25.00 | 50 |
| D08 | Creme Brulee | Dessert | 45.00 | 50 |

At "Enter item code", type the **code** (for example `M01`), not the name. Codes are not case sensitive.

## How to run

Requires the Java Development Kit (JDK) 8 or newer.

```
javac *.java
java OrderingApp
```

In VS Code, open `OrderingApp.java` and press **Run**.

### How to use it

1. At `Choose:` type `1` to view the menu, `2` to place an order, or `0` to exit.
2. When placing an order, type `1` for Student or `2` for Regular.
3. Type an item code, then a quantity. Repeat for more items.
4. Type `CANCEL` to void order and proceed to another order after.
5. Type `DONE` to finish the order and see the receipt.

### Sample run

[1] View menu\
[2] Place order\
[0] Exit\
Choose: 1

VIEW MENU\
[1] Meals only\
[2] Desserts only\
[3] Show all\
Choose: 3

Meal: M01  Chicken Adobo with Iced Tea      PHP  80.00  Stock: 50\
Meal: M02  Fried Rice with Water            PHP  60.00  Stock: 50\
Meal: M03  Pancit Canton with Mango Juice   PHP  70.00  Stock: 50\
Meal: M04  Burger Steak with Coke           PHP  80.00  Stock: 50\
Dessert: D05  Mango Pudding                    PHP  50.00  Stock: 50\
Dessert: D06  Tiramisu                         PHP  30.00  Stock: 50\
Dessert: D07  Chocolate Cake                   PHP  25.00  Stock: 50\
Dessert: D08  Creme Brulee                     PHP  45.00  Stock: 50

[1] View menu\
[2] Place order\
[0] Exit\
Choose: 2

[1] Student (10% discount)\
[2] Regular\
Customer type: 2\
Enter item code (or DONE/CANCEL): m01\
Quantity: 20\
Enter item code (or DONE): cancel\
enter code you want to cancel: m01\
Cancelled: 20x Chicken Adobo with Iced Tea\
Enter item code (or DONE/CANCEL): m03\
Quantity: 10\
Enter item code (or DONE/CANCEL): done

Promo Applied: PHP 20.00 off for every PHP 150.00 purchase.

RECEIPT\
Customer: Regular\
Subtotal: PHP 700.00\
Customer Discount: PHP 0.00\
Promo Discount: PHP 80.00\
TOTAL: PHP 620.00

[1] View menu\
[2] Place order\
[0] Exit\
Choose:

Viewing the menu afterwards shows `M03` with `Stock: 40`.