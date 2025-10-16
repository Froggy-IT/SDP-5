package ecommerce.model;
import java.util.ArrayList;
import java.util.List;
public class Cart {
    private List<String> items = new ArrayList<>();
    private double total;
    public void addItem(String name, double price) {
        items.add(name);
        total += price;
    }
    public List<String> getItems() {
        return items;
    }
    public double getTotal() {
        return total;
    }
}