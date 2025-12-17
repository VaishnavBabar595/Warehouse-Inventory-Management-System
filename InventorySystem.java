import java.util.*;

/* Generic Inventory Class */
class Inventory<T> {
    private List<T> items = new ArrayList<>();

    public void addItem(T item) {
        items.add(item);
        System.out.println("Added: " + item);
    }

    public boolean removeItem(T item) {
        boolean removed = items.remove(item);
        if (removed) System.out.println("Removed: " + item);
        else System.out.println("Item not found: " + item);
        return removed;
    }

    public List<T> getItems() {
        return items;
    }

    public void displayItems() {
        if (items.isEmpty()) {
            System.out.println("No items in inventory.");
            return;
        }
        System.out.println("Items in inventory:");
        for (T it : items) {
            System.out.println("- " + it);
        }
    }
}

/* Product Class */
class Product {
    private String id;
    private String name;
    private int quantity;
    private double price;

    public Product(String id, String name, int quantity, double price) {
        this.id = id.trim();
        this.name = name.trim();
        this.quantity = Math.max(0, quantity);
        this.price = Math.max(0.0, price);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }

    public void setQuantity(int quantity) {
        this.quantity = Math.max(0, quantity);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product p = (Product) o;
        return id.equalsIgnoreCase(p.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id.toLowerCase());
    }

    @Override
    public String toString() {
        return String.format("%s | %s | Qty: %d | ₹%.2f",
                id, name, quantity, price);
    }
}

/* Main System */
public class InventorySystem {
    private static final Scanner sc = new Scanner(System.in);
    private static final Inventory<Product> inventory = new Inventory<>();

    public static void main(String[] args) {
        seedSampleData();

        while (true) {
            printMenu();
            try {
                System.out.print("Enter choice: ");
                int choice = Integer.parseInt(sc.nextLine().trim());

                switch (choice) {
                    case 1 -> addProduct();
                    case 2 -> removeProduct();
                    case 3 -> updateStock();
                    case 4 -> inventory.displayItems();
                    case 5 -> searchProduct();
                    case 6 -> lowStockReport();
                    case 7 -> {
                        System.out.println("Exiting... Thank you!");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== INVENTORY MANAGEMENT SYSTEM ===");
        System.out.println("1. Add Product");
        System.out.println("2. Remove Product");
        System.out.println("3. Update Stock");
        System.out.println("4. View All Products");
        System.out.println("5. Search Product");
        System.out.println("6. Low Stock Report");
        System.out.println("7. Exit");
    }

    private static void addProduct() {
        System.out.print("Enter ID: ");
        String id = sc.nextLine().trim();
        if (findById(id) != null) {
            System.out.println("Product already exists.");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Quantity: ");
        int qty = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Price: ");
        double price = Double.parseDouble(sc.nextLine());

        inventory.addItem(new Product(id, name, qty, price));
    }

    private static void removeProduct() {
        System.out.print("Enter Product ID: ");
        Product p = findById(sc.nextLine().trim());
        if (p == null) System.out.println("Product not found.");
        else inventory.removeItem(p);
    }

    private static void updateStock() {
        System.out.print("Enter Product ID: ");
        Product p = findById(sc.nextLine().trim());
        if (p == null) {
            System.out.println("Product not found.");
            return;
        }

        System.out.print("Enter new quantity: ");
        int q = Integer.parseInt(sc.nextLine());
        p.setQuantity(q);
        System.out.println("Updated: " + p);
    }

    private static void searchProduct() {
        System.out.print("Enter ID or Name: ");
        String term = sc.nextLine().toLowerCase();

        boolean found = false;
        for (Product p : inventory.getItems()) {
            if (p.getId().equalsIgnoreCase(term) ||
                p.getName().toLowerCase().contains(term)) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) System.out.println("No product found.");
    }

    private static void lowStockReport() {
        System.out.print("Enter threshold: ");
        int t = Integer.parseInt(sc.nextLine());

        for (Product p : inventory.getItems()) {
            if (p.getQuantity() <= t) {
                System.out.println(p);
            }
        }
    }

    private static Product findById(String id) {
        for (Product p : inventory.getItems()) {
            if (p.getId().equalsIgnoreCase(id)) return p;
        }
        return null;
    }

    private static void seedSampleData() {
        inventory.addItem(new Product("P101", "Notebook A4", 20, 45.0));
        inventory.addItem(new Product("P102", "Ball Pen Blue", 100, 5.5));
        inventory.addItem(new Product("P103", "Marker Black", 8, 25.0));
    }
}

