package shop;

import bank.Bank;
import bank.BankAccount;
import java.util.LinkedHashMap;
import java.util.Map;

public class Order {
    private final Map<Product, Integer> orderItems;
    private final double totalAmount;
    private boolean paid = false;

    public Order(Cart cart) {
        if (cart == null || cart.isEmpty() || cart.getTotalPrice() <= 0) {
            throw new IllegalArgumentException("Нельзя создать заказ из пустой корзины");
        }
        this.orderItems = new LinkedHashMap<>(cart.getItems());
        this.totalAmount = cart.getTotalPrice();
    }

    public boolean pay(Bank bank, BankAccount customerAccount, Warehouse warehouse, Cart cart) {
        if (paid) {
            System.out.println("Ошибка оплаты: заказ уже был оплачен ранее.");
            return false;
        }
        if (totalAmount <= 0) {
            System.out.println("Ошибка оплаты: сумма заказа должна быть положительной.");
            return false;
        }

        // Проверяем, не разобрали ли товары со склада к моменту оплаты
        for (Map.Entry<Product, Integer> entry : orderItems.entrySet()) {
            if (warehouse.getAvailableQuantity(entry.getKey()) < entry.getValue()) {
                System.out.println("Ошибка оплаты: товара '" + entry.getKey().getName() + "' больше нет в нужном количестве.");
                return false;
            }
        }

        // Проводим оплату через банковский модуль (магазин не меняет баланс сам)
        boolean paymentSuccess = bank.withdraw(customerAccount.getAccountNumber(), totalAmount);

        if (!paymentSuccess) {
            System.out.println("Оплата отклонена банком. Заказ не оформлен.");
            return false;
        }

        // Если банк одобрил списание — списываем товары со склада и чистим корзину
        for (Map.Entry<Product, Integer> entry : orderItems.entrySet()) {
            warehouse.removeStock(entry.getKey(), entry.getValue());
        }
        cart.clear();
        this.paid = true;
        System.out.printf("Заказ успешно оплачен на сумму %.2f руб.!%n", totalAmount);
        return true;
    }

    public boolean isPaid() {
        return paid;
    }
}
