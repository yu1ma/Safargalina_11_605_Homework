package shop;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class Cart {
    private final Warehouse warehouse;
    private final Map<Product, Integer> items = new LinkedHashMap<>();

    public Cart(Warehouse warehouse) {
        this.warehouse = warehouse;
    }

    public boolean addItem(Product product, int quantity) {
        if (product == null || !warehouse.hasProduct(product)) {
            System.out.println("Ошибка корзины: товар не найден на складе.");
            return false;
        }
        if (quantity <= 0) {
            System.out.println("Ошибка корзины: количество должно быть больше 0.");
            return false;
        }

        int currentInCart = items.getOrDefault(product, 0);
        int totalWanted = currentInCart + quantity;

        if (totalWanted > warehouse.getAvailableQuantity(product)) {
            System.out.println("Ошибка корзины: недостаточно товара '" + product.getName() + "' на складе.");
            return false;
        }

        items.put(product, totalWanted);
        return true;
    }

    public double getTotalPrice() {
        double total = 0;
        for (Map.Entry<Product, Integer> entry : items.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        return total;
    }

    public Map<Product, Integer> getItems() {
        return Collections.unmodifiableMap(items);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void clear() {
        items.clear();
    }

    public void printCart() {
        System.out.println("--- Корзина покупателя ---");
        if (items.isEmpty()) {
            System.out.println("Корзина пуста.");
        } else {
            for (Map.Entry<Product, Integer> entry : items.entrySet()) {
                Product p = entry.getKey();
                int qty = entry.getValue();
                System.out.printf("%s x %d шт. = %.2f руб.%n", p.getName(), qty, p.getPrice() * qty);
            }
            System.out.printf("Итого к оплате: %.2f руб.%n", getTotalPrice());
        }
        System.out.println("--------------------------");
    }
}
