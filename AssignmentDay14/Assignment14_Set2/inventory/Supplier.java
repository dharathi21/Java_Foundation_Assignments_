package inventory;

public class Supplier implements Comparable<Supplier> {

    private int supplierId;
    private String supplierName;

    public Supplier(int supplierId, String supplierName) {
        this.supplierId = supplierId;
        this.supplierName = supplierName;
    }

    public int getSupplierId() {
        return supplierId;
    }

    @Override
    public String toString() {
        return supplierId + " - " + supplierName;
    }

    @Override
    public int compareTo(Supplier other) {
        return Integer.compare(this.supplierId, other.supplierId);
    }
}