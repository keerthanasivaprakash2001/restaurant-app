package main.java.com.restaurant.app;

import main.java.com.restaurant.exceptions.DuplicateEntryException;
import main.java.com.restaurant.exceptions.MenuSelectionException;
import main.java.com.restaurant.exceptions.ResourceNotFoundException;
import main.java.com.restaurant.models.Customer;
import main.java.com.restaurant.models.MenuItem;
import main.java.com.restaurant.models.Order;
import main.java.com.restaurant.services.CustomerService;
import main.java.com.restaurant.services.MenuService;
import main.java.com.restaurant.services.OrderService;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;


public class RestaurantApp {
    private static final Scanner sc = new Scanner(System.in);
    private static final MenuService menuService = new MenuService();
    private static final CustomerService customerService = new CustomerService();
    private static final OrderService orderService = new OrderService();


    public static void main(String[] args) {
        seedSampleData();
        while (true) {
            try {
                showMainMenu();
                int choice = Integer.parseInt(sc.nextLine().trim());
                switch (choice) {
                    case 1: menuMenu(); break;
                    case 2: customerMenu(); break;
                    case 3: orderMenu(); break;
                    case 4: System.out.println("Goodbye!"); return;
                    default: throw new MenuSelectionException("Please choose between 1-4");
                }
            } catch (MenuSelectionException e) {
                System.out.println("Invalid selection: " + e.getMessage());
            } catch (InputMismatchException | NumberFormatException e) {
                System.out.println("Invalid input — please enter numbers only.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
    private static void showMainMenu() {
        System.out.println(" === MAIN MENU ===");
                System.out.println("1. Menu Management");
        System.out.println("2. Customer Management");
        System.out.println("3. Order Management");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
    }


    // --- Menu Management ---
    private static void menuMenu() throws Exception {
        System.out.println("-- MENU MANAGEMENT --");
                System.out.println("1. Add Menu Item");
        System.out.println("2. View All Menu Items");
        System.out.println("3. Update Menu Item");
        System.out.println("4. Delete Menu Item");
        System.out.println("5. Back");
        System.out.print("Choice: ");
        int c = Integer.parseInt(sc.nextLine().trim());
        switch (c) {
            case 1: addMenuItem(); break;
            case 2: viewMenuItems(); break;
            case 3: updateMenuItem(); break;
            case 4: deleteMenuItem(); break;
            case 5: return;
            default: throw new MenuSelectionException("choose 1-5");
        }
    }
    private static void addMenuItem() {
        try {
            System.out.print("ID: "); int id = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Name: "); String name = sc.nextLine().trim();
            System.out.print("Price: "); double price = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Category: "); String category = sc.nextLine().trim();
            menuService.addMenuItem(new MenuItem(id, name, price, category));
            System.out.println("Menu item added.");
        } catch (DuplicateEntryException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number input.");
        }
    }


    private static void viewMenuItems() {
        List<MenuItem> items = menuService.viewAll();
        if (items.isEmpty()) System.out.println("No menu items.");
        else items.forEach(System.out::println);
    }


    private static void updateMenuItem() {
        try {
            System.out.print("ID to update: "); int id = Integer.parseInt(sc.nextLine().trim());
            System.out.print("New name: "); String name = sc.nextLine().trim();
            System.out.print("New price: "); double price = Double.parseDouble(sc.nextLine().trim());
            System.out.print("New category: "); String cat = sc.nextLine().trim();
            menuService.updateMenuItem(id, name, price, cat);
            System.out.println("Updated.");
        } catch (ResourceNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    private static void deleteMenuItem() {
        try {
            System.out.print("ID to delete: "); int id = Integer.parseInt(sc.nextLine().trim());
            menuService.deleteMenuItem(id);
            System.out.println("Deleted.");
        } catch (ResourceNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    // --- Customer Management ---
    private static void customerMenu() throws Exception {
        System.out.println(" -- CUSTOMER MANAGEMENT --");
                System.out.println("1. Add Customer");
        System.out.println("2. View All Customers");
        System.out.println("3. Update Customer");
        System.out.println("4. Delete Customer");
        System.out.println("5. Back");
        System.out.print("Choice: ");
        int c = Integer.parseInt(sc.nextLine().trim());
        switch (c) {
            case 1: addCustomer(); break;
            case 2: viewCustomers(); break;
            case 3: updateCustomer(); break;
            case 4: deleteCustomer(); break;
            case 5: return;
            default: throw new MenuSelectionException("choose 1-5");
        }
    }
    private static void addCustomer() {
        try {
            System.out.print("ID: "); int id = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Name: "); String name = sc.nextLine().trim();
            System.out.print("Phone: "); String phone = sc.nextLine().trim();
            customerService.addCustomer(new Customer(id, name, phone));
            System.out.println("Customer added.");
        } catch (DuplicateEntryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    private static void viewCustomers() {
        List<Customer> list = customerService.viewAll();
        if (list.isEmpty()) System.out.println("No customers.");
        else list.forEach(System.out::println);
    }
    private static void updateCustomer() {
        try {
            System.out.print("ID to update: "); int id = Integer.parseInt(sc.nextLine().trim());
            System.out.print("New name: "); String name = sc.nextLine().trim();
            System.out.print("New phone: "); String phone = sc.nextLine().trim();
            customerService.updateCustomer(id, name, phone);
            System.out.println("Updated.");
        } catch (ResourceNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    private static void deleteCustomer() {
        try {
            System.out.print("ID to delete: "); int id = Integer.parseInt(sc.nextLine().trim());
            customerService.deleteCustomer(id);
            System.out.println("Deleted.");
        } catch (ResourceNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    private static void orderMenu() throws Exception {
        System.out.println(" -- ORDER MANAGEMENT --");
                System.out.println("1. Create Order");
        System.out.println("2. Add Item to Order");
        System.out.println("3. Remove Item from Order");
        System.out.println("4. View Orders");
        System.out.println("5. Cancel Order");
        System.out.println("6. Back");
        System.out.print("Choice: ");
        int c = Integer.parseInt(sc.nextLine().trim());
        switch (c) {
            case 1: createOrder(); break;
            case 2: addItemToOrder(); break;
            case 3: removeItemFromOrder(); break;
            case 4: viewOrders(); break;
            case 5: cancelOrder(); break;
            case 6: return;
            default: throw new MenuSelectionException("choose 1-6");
        }
    }


    private static void createOrder() {
        try {
            System.out.print("Order ID: "); int oid = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Customer ID: "); int cid = Integer.parseInt(sc.nextLine().trim());
            if (customerService.findById(cid) == null) { System.out.println("Customer doesn't exist."); return; }
            orderService.createOrder(oid, cid);
            System.out.println("Order created.");
        } catch (DuplicateEntryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    private static void addItemToOrder() {
        try {
            System.out.print("Order ID: "); int oid = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Menu Item ID: "); int mid = Integer.parseInt(sc.nextLine().trim());
            MenuItem mi = menuService.findById(mid);
            if (mi == null) { System.out.println("Menu item not found."); return; }
            orderService.addItemToOrder(oid, mi);
            System.out.println("Item added.");
        } catch (ResourceNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    private static void removeItemFromOrder() {
        try {
            System.out.print("Order ID: "); int oid = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Menu Item ID to remove: "); int mid = Integer.parseInt(sc.nextLine().trim());
            orderService.removeItemFromOrder(oid, mid);
            System.out.println("Item removed.");
        } catch (ResourceNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    private static void viewOrders() {
        List<Order> list = orderService.viewOrders();
        if (list.isEmpty()) System.out.println("No orders.");
        else list.forEach(System.out::println);
    }


    private static void cancelOrder() {
        try {
            System.out.print("Order ID to cancel: "); int oid = Integer.parseInt(sc.nextLine().trim());
            orderService.cancelOrder(oid);
            System.out.println("Cancelled.");
        } catch (ResourceNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    // --- Seed some sample data ---
    private static void seedSampleData() {
        try {
            menuService.addMenuItem(new MenuItem(1, "Masala Dosa", 80.0, "Breakfast"));
            menuService.addMenuItem(new MenuItem(2, "Paneer Butter Masala", 180.0, "Main"));
            menuService.addMenuItem(new MenuItem(3, "Gulab Jamun", 50.0, "Dessert"));


            customerService.addCustomer(new Customer(101, "Ram", "9999999999"));
            customerService.addCustomer(new Customer(102, "Sita", "8888888888"));
        } catch (Exception ignored) {}
    }
}
