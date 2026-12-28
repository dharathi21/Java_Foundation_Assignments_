package inventory;

import java.util.*;

public class Main {

    public static void main(String[] args) {



        System.out.println("TASK 1: INVENTORY");

        Inventory inventory = new Inventory();

        inventory.addProduct(
                new Product("P101", "Laptop", "Electronics", 25));

        inventory.addProduct(
                new Product("P102", "Mouse", "Electronics", 5));

        inventory.addProduct(
                new Product("P103", "Chair", "Furniture", 15));

        inventory.updateStock("P102", 12);

        inventory.removeProduct("P104");

        System.out.println("\nAvailable Products:");
        inventory.showProducts();

        inventory.showLowStock();


        System.out.println("\nTASK 2: PRODUCT SORTING");

        List<Product> products =
                new ArrayList<>(inventory.getAllProducts());


        Collections.sort(products);

        System.out.println("\nSorted by Name:");
        products.forEach(System.out::println);

        products.sort(
                Comparator.comparing(Product::getCategory)
                        .thenComparing(
                                Comparator.comparingInt(
                                        Product::getStock).reversed())
                        .thenComparing(Product::getName)
        );

        System.out.println("\nCategory, Stock Descending, Name:");
        products.forEach(System.out::println);


        products.sort(
                Comparator.comparingInt(Product::getStock)
                        .reversed()
        );

        System.out.println("\nStock Descending:");
        products.forEach(System.out::println);


        System.out.println("\nTASK 3: ACTIVITY LOG");

        inventory.addActivity("Added Laptop");
        inventory.addActivity("Updated Mouse");
        inventory.addActivity("Removed Table");
        inventory.addActivity("Added Keyboard");
        inventory.addActivity("Updated Chair");
        inventory.addActivity("Added Monitor");
        inventory.addActivity("Updated Laptop");
        inventory.addActivity("Removed Mouse");


        inventory.showActivity();



        System.out.println("\nTASK 4: GENERIC REPOSITORY");

        Repository<Product> productRepository =
                new Repository<>();

        productRepository.add(
                new Product("P201", "Monitor", "Electronics", 20));

        productRepository.add(
                new Product("P202", "Keyboard", "Electronics", 15));

        productRepository.sort();

        System.out.println("Product Repository:");
        productRepository.getAll().forEach(System.out::println);


        Repository<Supplier> supplierRepository =
                new Repository<>();

        supplierRepository.add(new Supplier(103, "ABC Suppliers"));
        supplierRepository.add(new Supplier(101, "XYZ Suppliers"));
        supplierRepository.add(new Supplier(102, "PQR Suppliers"));

        supplierRepository.sort();

        System.out.println("\nSupplier Repository:");
        supplierRepository.getAll().forEach(System.out::println);


        System.out.println("\nTASK 5: AUTOBOXING");

        int number = 100;

        Integer boxed = number;

        System.out.println("Primitive: " + number);
        System.out.println("Wrapper: " + boxed);
        Integer a = 100;
        Integer b = 100;

        Integer x = 200;
        Integer y = 200;

        System.out.println("\nINTEGER CACHE");

        System.out.println(a == b);
        System.out.println(x == y);

        System.out.println("\nEQUALS VS ==");

        System.out.println(a.equals(b));

        System.out.println(x.equals(y));
    }
}