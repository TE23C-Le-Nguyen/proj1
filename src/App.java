import java.util.ArrayList;
import java.util.Scanner;

public class App {
static ArrayList<Order> orders = new ArrayList<>();
static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) throws Exception {
   boolean running = true;

        while (running) {
            System.out.println("Sigma company");
            System.out.println("Add order");
            System.out.println("List orders");
            System.out.println("Show profit");
            System.out.println("Remove order");
            System.out.println("Exit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> addOrder();
                case 2 -> listOrders();
                case 3 -> showProfit();
                case 4 -> removeOrder();
                case 5 -> running = false;
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void addOrder() {
        System.out.println("\n Choose building:");
        System.out.println("1. Villa");
        System.out.println("2. Townhouse");
        System.out.println("3. Garage");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1 -> orders.add(new Order("Villa", 4500000));
            case 2 -> orders.add(new Order("Townhouse", 3200000));
            case 3 -> orders.add(new Order("Garage", 750000));
            default -> System.out.println("Invalid choice");
        }
    }

    static void listOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders yet.");
            return;
        }

        for (int i = 0; i < orders.size(); i++) {
            System.out.println((i + 1) + ". " + orders.get(i));
        }
    }

    static void showProfit() {
        int total = 0;
        for (Order o : orders) {
            total += o.price;
        }
        System.out.println("Total profit: " + total + " kr");
    }

    static void removeOrder() {
        listOrders();
        System.out.print("Enter number to remove: ");
        int index = scanner.nextInt();

        if (index > 0 && index <= orders.size()) {
            orders.remove(index - 1);
            System.out.println("Order removed!");
        } else {
            System.out.println("Invalid number!");
        }
    }
        }
        //😛😛😛

