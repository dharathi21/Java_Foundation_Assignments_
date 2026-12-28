package inventory;

import java.util.*;

public class Repository<T extends Comparable<T>> {

    private List<T> items = new ArrayList<>();

    public void add(T item) {
        items.add(item);
    }

    public void remove(T item) {
        items.remove(item);
    }

    public List<T> getAll() {
        return items;
    }

    public void sort() {
        Collections.sort(items);
    }
}