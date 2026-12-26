package bank;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Bank {
    private final Map<String, BankAccount> accounts = new HashMap<>();
    private final List<PaymentOperation> history = new ArrayList<>();
    private int accountCounter = 1000;

    public BankAccount openAccount(String owner, double initialBalance) {
        if (owner == null || owner.isBlank() || initialBalance < 0) {
            System.out.println("Ошибка открытия счёта: некорректные данные.");
            return null;
        }
        accountCounter++;
        String accountNumber = "ACC-" + accountCounter;
        BankAccount account = new BankAccount(owner, accountNumber, initialBalance);
        accounts.put(accountNumber, account);
        return account;
    }

    public BankAccount findAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public boolean deposit(String accountNumber, double amount) {
        BankAccount acc = findAccount(accountNumber);
        if (acc == null) {
            history.add(new PaymentOperation("ПОПОЛНЕНИЕ", amount, null, accountNumber, false, "Счёт не найден"));
            return false;
        }
        if (amount <= 0) {
            history.add(new PaymentOperation("ПОПОЛНЕНИЕ", amount, null, accountNumber, false, "Сумма должна быть больше 0"));
            return false;
        }

        acc.deposit(amount);
        history.add(new PaymentOperation("ПОПОЛНЕНИЕ", amount, null, accountNumber, true, "ОК"));
        return true;
    }

    public boolean withdraw(String accountNumber, double amount) {
        BankAccount acc = findAccount(accountNumber);
        if (acc == null) {
            history.add(new PaymentOperation("СНЯТИЕ", amount, accountNumber, null, false, "Счёт не найден"));
            return false;
        }
        if (amount <= 0) {
            history.add(new PaymentOperation("СНЯТИЕ", amount, accountNumber, null, false, "Сумма должна быть больше 0"));
            return false;
        }
        if (acc.getBalance() < amount) {
            history.add(new PaymentOperation("СНЯТИЕ", amount, accountNumber, null, false, "Недостаточно средств"));
            return false;
        }

        acc.withdraw(amount);
        history.add(new PaymentOperation("СНЯТИЕ", amount, accountNumber, null, true, "ОК"));
        return true;
    }

    public boolean transfer(String fromAccountNumber, String toAccountNumber, double amount) {
        if (fromAccountNumber != null && fromAccountNumber.equals(toAccountNumber)) {
            history.add(new PaymentOperation("ПЕРЕВОД", amount, fromAccountNumber, toAccountNumber, false, "Перевод самому себе запрещён"));
            return false;
        }

        BankAccount from = findAccount(fromAccountNumber);
        BankAccount to = findAccount(toAccountNumber);

        if (from == null || to == null) {
            history.add(new PaymentOperation("ПЕРЕВОД", amount, fromAccountNumber, toAccountNumber, false, "Один из счетов не найден"));
            return false;
        }
        if (amount <= 0) {
            history.add(new PaymentOperation("ПЕРЕВОД", amount, fromAccountNumber, toAccountNumber, false, "Сумма должна быть больше 0"));
            return false;
        }
        if (from.getBalance() < amount) {
            history.add(new PaymentOperation("ПЕРЕВОД", amount, fromAccountNumber, toAccountNumber, false, "Недостаточно средств"));
            return false;
        }

        // Атомарная операция: сначала всё проверили, затем списали и зачислили
        from.withdraw(amount);
        to.deposit(amount);
        history.add(new PaymentOperation("ПЕРЕВОД", amount, fromAccountNumber, toAccountNumber, true, "ОК"));
        return true;
    }

    public void printHistory() {
        System.out.println("=== ИСТОРИЯ ОПЕРАЦИЙ БАНКА ===");
        for (PaymentOperation op : history) {
            System.out.println(op);
        }
        System.out.println("==============================\n");
    }
}
