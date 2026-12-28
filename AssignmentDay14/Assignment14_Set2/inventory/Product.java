package inventory;

public class Product implements Comparable<Product> {

    private String sku;
    private String name;
    private String category;
    private int stock;

    public Product(String sku, String name,
                   String category, int stock) {

        this.sku = sku;
        this.name = name;
        this.category = category;
        this.stock = stock;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public int compareTo(Product other) {
        return this.name.compareToIgnoreCase(other.name);
    }

    @Override
    public String toString() {
        return sku + " | " + name +
                " | " + category +
                " | Stock: " + stock;
    }
}