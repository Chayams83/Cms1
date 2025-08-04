package nceh.cms1;

import java.util.HashMap;
import java.util.Scanner;

public class custimpl implements custservices {

    static private HashMap<Integer, customer> cms1 = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    @Override
    public void custAdd() {
        System.out.println("Enter customer details");

        System.out.print("Enter customer ID: ");
        int id = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        System.out.print("Enter customer place: ");
        String place = sc.nextLine();

        System.out.print("Enter customer address: ");
        String address = sc.nextLine(); 

        System.out.print("Enter customer email: ");
        String email = sc.nextLine();

        System.out.print("Enter customer contact: ");
        long contact = sc.nextLong();

        customer cust = new customer(id, name, place, address, email, contact);

        if (!cms1.containsKey(id)) {
            cms1.put(id, cust);
            System.out.println("Customer added successfully.");
        } else {
            System.out.println("Customer already registered.");
        }
    }

    @Override
    public customer custSearch(int custId) {
        return cms1.get(custId);
    }

    @Override
    public void removecustomer(int custId) {
        if (cms1.containsKey(custId)) {
            cms1.remove(custId);
            System.out.println("Customer removed successfully.");
        } else {
            System.out.println("Customer ID not found.");
        }
    }

    @Override
    public void printcust() {
        if (cms1.isEmpty()) {
            System.out.println("No customers registered.");
        } else {
            for (customer c : cms1.values()) {
                System.out.println(c);
            }
        }
    }

    public static void main(String[] args) {
        custimpl c = new custimpl();

        while (true) {
            System.out.println("\n1. Add customer");
            System.out.println("2. Remove customer by ID");
            System.out.println("3. Search customer");
            System.out.println("4. Print all customers");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int ch = sc.nextInt();
            switch (ch) {
                case 1:
                    c.custAdd();
                    break;
                case 2:
                    System.out.print("Enter customer ID: ");
                    int id = sc.nextInt();
                    c.removecustomer(id);
                    break;
                case 3:
                    System.out.print("Enter customer ID: ");
                    id = sc.nextInt();
                    customer cust = c.custSearch(id);
                    if (cust != null) {
                        System.out.println(cust);
                    } else {
                        System.out.println("No customer found with this ID.");
                    }
                    break;
                case 4:
                    c.printcust();
                    break;
                case 5:
                    System.out.println("Exit");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
