package shop;

import java.util.HashMap;
import java.util.Map;

public class Warehouse {
    private final Map<Product, Integer> stock = new HashMap<>();

    public void addProduct(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Товар не может быть null");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Нельзя зарегистрировать отрицательный остаток");
        }
        stock.put(product, stock.getOrDefault(product, 0) + quantity);
    }

    public int getAvailableQuantity(Product product) {
        return stock.getOrDefault(product, 0);
    }

    public boolean hasProduct(Product product) {
        return stock.containsKey(product);
    }

    public void removeStock(Product product, int quantity) {
        int current = getAvailableQuantity(product);
        if (quantity <= 0 || current < quantity) {
            throw new IllegalStateException("Недостаточно товара на складе: " + product.getName());
        }
        stock.put(product, current - quantity);
    }

    public void printStock() {
        System.out.println("--- Остатки на складе ---");
        for (Map.Entry<Product, Integer> entry : stock.entrySet()) {
            System.out.println(entry.getKey() + " — " + entry.getValue() + " шт.");
        }
        System.out.println("-------------------------");
    }
}
