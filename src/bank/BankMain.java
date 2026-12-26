package bank;

public class BankMain {
    public static void main(String[] args) {
        Bank bank = new Bank();

        BankAccount ivan = bank.openAccount("Иван Иванов", 5000);
        BankAccount anna = bank.openAccount("Анна Смирнова", 1000);

        System.out.println("Открыты счета:");
        System.out.println(ivan);
        System.out.println(anna + "\n");

        // Успешные операции
        bank.deposit(ivan.getAccountNumber(), 2000);
        bank.withdraw(anna.getAccountNumber(), 300);
        bank.transfer(ivan.getAccountNumber(), anna.getAccountNumber(), 1500);

        // Ошибочные операции (должны отклоняться и попадать в историю)
        bank.withdraw(anna.getAccountNumber(), 10000); // не хватит денег
        bank.deposit(ivan.getAccountNumber(), -500);   // отрицательная сумма
        bank.transfer(ivan.getAccountNumber(), ivan.getAccountNumber(), 100); // самому себе
        bank.transfer(ivan.getAccountNumber(), "ACC-9999", 100); // несуществующий счёт

        System.out.println("Итоговые балансы:");
        System.out.println(ivan);
        System.out.println(anna + "\n");

        bank.printHistory();
    }
}
