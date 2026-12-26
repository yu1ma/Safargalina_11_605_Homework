package bank;

public class PaymentOperation {
    private final String type;          // ПОПОЛНЕНИЕ, СНЯТИЕ, ПЕРЕВОД
    private final double amount;
    private final String fromAccount;
    private final String toAccount;
    private final boolean success;
    private final String reason;

    public PaymentOperation(String type, double amount, String fromAccount, String toAccount, boolean success, String reason) {
        this.type = type;
        this.amount = amount;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.success = success;
        this.reason = reason;
    }

    public String getType() { return type; }
    public double getAmount() { return amount; }
    public String getFromAccount() { return fromAccount; }
    public String getToAccount() { return toAccount; }
    public boolean isSuccess() { return success; }

    @Override
    public String toString() {
        String status = success ? "УСПЕШНО" : "ОТКЛОНЕНО (" + reason + ")";
        String participants = "";
        if (fromAccount != null && toAccount != null) {
            participants = fromAccount + " -> " + toAccount;
        } else if (fromAccount != null) {
            participants = "со счёта " + fromAccount;
        } else if (toAccount != null) {
            participants = "на счёт " + toAccount;
        }
        return String.format("[%s] %s | Сумма: %.2f руб. | %s", status, type, amount, participants);
    }
}
