import java.util.ArrayList;
import java.util.Scanner;

class Medicine {
    int id;
    String name;
    double price;
    int quantity;

    Medicine(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}

class Sale {
    int medicineId;
    int quantity;
    double total;

    Sale(int medicineId, int quantity, double total) {
        this.medicineId = medicineId;
        this.quantity = quantity;
        this.total = total;
    }
}

public class PharmacyManagementSystem {
    static ArrayList<Medicine> medicines = new ArrayList<>();
    static ArrayList<Sale> sales = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static int medicineIdCounter = 1;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Pharmacy Management System ---");
            System.out.println("1. Add Medicine");
            System.out.println("2. View Medicines");
            System.out.println("3. Record Sale");
            System.out.println("4. View Sales");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    addMedicine();
                    break;
                case 2:
                    viewMedicines();
                    break;
                case 3:
                    recordSale();
                    break;
                case 4:
                    viewSales();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static int readInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Invalid input. Enter a number: ");
            sc.next();
        }
        int value = sc.nextInt();
        sc.nextLine();
        return value;
    }

    private static double readPositiveDouble() {
        while (true) {
            while (!sc.hasNextDouble()) {
                System.out.print("Invalid input. Enter a valid price: ");
                sc.next();
            }
            double value = sc.nextDouble();
            sc.nextLine();
            if (value >= 0) {
                return value;
            }
            System.out.print("Price cannot be negative. Enter again: ");
        }
    }

    public static void addMedicine() {
        System.out.print("Enter Medicine Name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Medicine name cannot be empty.");
            return;
        }

        System.out.print("Enter Price: ");
        double price = readPositiveDouble();

        System.out.print("Enter Quantity: ");
        int quantity = readInt();
        if (quantity < 0) {
            System.out.println("Quantity cannot be negative.");
            return;
        }

        medicines.add(new Medicine(medicineIdCounter++, name, price, quantity));
        System.out.println("Medicine added successfully!");
    }

    public static void viewMedicines() {
        System.out.println("\n--- Available Medicines ---");
        if (medicines.isEmpty()) {
            System.out.println("No medicines available.");
            return;
        }

        System.out.printf("%-5s %-20s %-10s %-10s\n", "ID", "Name", "Price", "Quantity");
        for (Medicine m : medicines) {
            System.out.printf("%-5d %-20s %-10.2f %-10d\n", m.id, m.name, m.price, m.quantity);
        }
    }

    public static void recordSale() {
        System.out.print("Enter Medicine ID: ");
        int id = readInt();

        System.out.print("Enter Quantity to Sell: ");
        int qty = readInt();
        if (qty <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }

        Medicine medicine = null;
        for (Medicine m : medicines) {
            if (m.id == id) {
                medicine = m;
                break;
            }
        }

        if (medicine == null) {
            System.out.println("Medicine not found!");
            return;
        }
        if (medicine.quantity < qty) {
            System.out.println("Insufficient stock! Available: " + medicine.quantity);
            return;
        }

        double total = medicine.price * qty;
        medicine.quantity -= qty;
        sales.add(new Sale(id, qty, total));
        System.out.println("Sale recorded successfully. Total: " + total);
        printInvoice(medicine, qty, total);
    }

    public static void printInvoice(Medicine medicine, int qty, double total) {
        System.out.println("\n--- Invoice ---");
        System.out.println("Medicine Name: " + medicine.name);
        System.out.println("Quantity: " + qty);
        System.out.println("Price per unit: " + medicine.price);
        System.out.println("Total Amount: " + total);
        System.out.println("---------------\n");
    }

    public static void viewSales() {
        System.out.println("\n--- Sales Records ---");
        if (sales.isEmpty()) {
            System.out.println("No sales recorded.");
            return;
        }

        System.out.printf("%-5s %-20s %-10s %-10s\n", "ID", "Medicine", "Quantity", "Total");
        for (Sale s : sales) {
            String medName = "";
            for (Medicine m : medicines) {
                if (m.id == s.medicineId) {
                    medName = m.name;
                    break;
                }
            }
            System.out.printf("%-5d %-20s %-10d %-10.2f\n", s.medicineId, medName, s.quantity, s.total);
        }
    }
}
