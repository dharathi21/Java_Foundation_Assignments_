package inventory;

import java.util.*;

public class Inventory {

    private HashMap<String, Product> products = new HashMap<>();

    private ArrayDeque<String> activityLog = new ArrayDeque<>();

    private static final int LOW_STOCK_LIMIT = 10;


    public void addProduct(Product product) {

        products.put(product.getSku(), product);

        addActivity("Added: " + product.getName());
    }

    public void updateStock(String sku, int stock) {

        Product product = products.get(sku);

        if (product != null) {

            product.setStock(stock);

            addActivity("Updated: " + product.getName()
                    + " Stock: " + stock);

        } else {
            System.out.println("Product not found");
        }
    }

    public void removeProduct(String sku) {

        Product product = products.remove(sku);

        if (product != null) {
            addActivity("Removed: " + product.getName());
        }
    }

    public void showLowStock() {

        System.out.println("Low Stock Products:");

        for (Product product : products.values()) {

            if (product.getStock() < LOW_STOCK_LIMIT) {
                System.out.println(product);
            }
        }
    }

    public void showProducts() {
        products.values().forEach(System.out::println);
    }


    public void addActivity(String activity) {

        if (activityLog.size() == 10) {
            activityLog.removeFirst();
        }

        activityLog.addLast(activity);
    }


    public void showActivity() {

        System.out.println("Recent Activity:");

        activityLog.forEach(System.out::println);
    }


    public Collection<Product> getAllProducts() {
        return products.values();
    }
}