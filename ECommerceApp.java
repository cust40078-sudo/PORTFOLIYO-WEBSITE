import java.util.*;

// --- 1. Custom Exceptions ---
class OutOfStockException extends Exception {
    public OutOfStockException(String msg) { super(msg); }
}

class InvalidPaymentException extends Exception {
    public InvalidPaymentException(String msg) { super(msg); }
}

// --- 2. Interfaces ---
interface Purchasable {
    void purchase(Customer c);
    String generateReceipt();
    boolean validatePayment(double amount);
}

// --- 3. Abstract and Concrete Product Classes ---
abstract class Product {
    protected String productID;
    protected String name;
    protected double price;
    protected int stock;
    protected double rating;

    public Product(String id, String name, double price, int stock) {
        this.productID = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.rating = 4.0;
    }

    public abstract double getDiscount();

    public double getFinalPrice() {
        return price - getDiscount();
    }

    public void reduceStock(int qty) throws OutOfStockException {
        if (stock < qty) {
            throw new OutOfStockException("Not enough stock for " + name + "!");
        }
        stock -= qty;
    }

    public String getName() { return name; }
    public String getID() { return productID; }
}

class Electronics extends Product implements Purchasable {
    private String brand;
    private int warrantyMonths;

    public Electronics(String id, String name, double price, int stock, String brand, int warranty) {
        super(id, name, price, stock);
        this.brand = brand;
        this.warrantyMonths = warranty;
    }

    @Override
    public double getDiscount() {
        return price * 0.10; // 10% off
    }

    @Override
    public void purchase(Customer c) { System.out.println("Processing electronics purchase..."); }

    @Override
    public String generateReceipt() { return "Electronics Receipt for " + name; }

    @Override
    public boolean validatePayment(double amount) { return amount > 0; }
}

class Book extends Product {
    private String author;
    private String isbn;

    public Book(String id, String name, double price, int stock, String author, String isbn) {
        super(id, name, price, stock);
        this.author = author;
        this.isbn = isbn;
    }

    @Override
    public double getDiscount() {
        return price * 0.15; // 15% off
    }
}

class Clothing extends Product {
    private String size;
    private String material;

    public Clothing(String id, String name, double price, int stock, String size, String material) {
        super(id, name, price, stock);
        this.size = size;
        this.material = material;
    }

    @Override
    public double getDiscount() {
        return price * 0.20; // 20% off
    }
}


class ShoppingCart {
    private ArrayList<CartItem> items = new ArrayList<>();

    private static class CartItem {
        Product product;
        int quantity;

        CartItem(Product p, int q) {
            this.product = p;
            this.quantity = q;
        }
    }

    public void addItem(Product p, int qty) {
        items.add(new CartItem(p, qty));
        System.out.println(p.getName() + " added to cart!");
    }

    public double getTotalPrice() {
        double total = 0;
        for (CartItem item : items) {
            total += item.product.getFinalPrice() * item.quantity;
        }
        return total;
    }

    public void checkout(Customer customer) throws Exception {
        if (items.isEmpty()) {
            throw new Exception("Cart is empty!");
        }

        // Check stock for all items first
        for (CartItem item : items) {
            item.product.reduceStock(item.quantity);
        }

        double total = getTotalPrice();
        Order newOrder = new Order("ORD" + (customer.getOrders().size() + 1), customer);
        
        for(CartItem item : items) {
            newOrder.addProduct(item.product);
        }
        
        customer.purchaseOrder(newOrder);
        System.out.println("Checkout Successful! Total: Rs " + total);
        items.clear();
    }
}


class Order {
    public String orderID;
    private Customer customer;
    private ArrayList<Product> products = new ArrayList<>();
    private String status;

    public Order(String id, Customer c) {
        this.orderID = id;
        this.customer = c;
        this.status = "Pending";
    }

    public void addProduct(Product p) { products.add(p); }
    
    @Override
    public String toString() {
        return "Order ID: " + orderID + " | Status: " + status + " | Items: " + products.size();
    }
}

class Customer {
    private String customerID;
    private String name;
    private ArrayList<Order> orders = new ArrayList<>();

    public Customer(String id, String name) {
        this.customerID = id;
        this.name = name;
    }

    public void purchaseOrder(Order order) {
        orders.add(order);
        System.out.println("Order #" + order.orderID + " placed!");
    }

    public ArrayList<Order> getOrders() { return orders; }
    public String getName() { return name; }
}


public class ECommerceApp {
    private static List<Product> productList = new ArrayList<>();
    private static ShoppingCart cart = new ShoppingCart();
    private static Customer currentCustomer = new Customer("C001", "Intern User");

    public static void main(String[] args) {
       
        productList.add(new Electronics("E1", "Laptop", 50000, 5, "Dell", 12));
        productList.add(new Book("B1", "Java Programming", 1200, 10, "James Gosling", "123-ABC"));
        productList.add(new Clothing("C1", "T-Shirt", 800, 20, "L", "Cotton"));

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- E-Commerce System ---");
            System.out.println("1. Browse Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. Proceed to Checkout");
            System.out.println("4. View Order History");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.println("\nAvailable Products:");
                        for (Product p : productList) {
                            System.out.println(p.getID() + ": " + p.getName() + " - Rs " + p.getFinalPrice());
                        }
                        break;
                    case 2:
                        System.out.print("Enter Product ID to add: ");
                        String id = sc.nextLine();
                        System.out.print("Enter Quantity: ");
                        int qty = Integer.parseInt(sc.nextLine());
                        
                        Product found = null;
                        for (Product p : productList) {
                            if (p.getID().equalsIgnoreCase(id)) found = p;
                        }
                        
                        if (found != null) cart.addItem(found, qty);
                        else System.out.println("Product not found!");
                        break;
                    case 3:
                        cart.checkout(currentCustomer);
                        break;
                    case 4:
                        System.out.println("\nOrder History for " + currentCustomer.getName() + ":");
                        if (currentCustomer.getOrders().isEmpty()) System.out.println("No orders found.");
                        for (Order o : currentCustomer.getOrders()) System.out.println(o);
                        break;
                    case 5:
                        System.out.println("Thank you for shopping!");
                        System.exit(0);
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}