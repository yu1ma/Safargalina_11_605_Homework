package bank;

public class BankAccount {
    private final String owner;
    private final String accountNumber;
    private double balance;

    public BankAccount(String owner, String accountNumber, double initialBalance) {
        if (owner == null || owner.isBlank()) {
            throw new IllegalArgumentException("Имя владельца не может быть пустым");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Начальный баланс не может быть отрицательным");
        }
        this.owner = owner;
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public String getOwner() {
        return owner;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    // Доступно только банку внутри пакета bank
    void deposit(double amount) {
        this.balance += amount;
    }

    void withdraw(double amount) {
        this.balance -= amount;
    }

    @Override
    public String toString() {
        return String.format("Счёт %s (Владелец: %s) | Баланс: %.2f руб.", accountNumber, owner, balance);
    }
}
