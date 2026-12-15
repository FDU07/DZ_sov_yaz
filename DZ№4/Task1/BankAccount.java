public class BankAccount {
    private String owner;
    private double balance;

    public BankAccount(String owner, double balance) {
        if (owner == null || owner.trim().isEmpty()) {
            throw new IllegalArgumentException("Владелец не может быть пустым");
        }
        if (balance < 0) {
            throw new IllegalArgumentException("Начальный баланс не может быть отрицательным");
        }
        this.owner = owner;
        this.balance = balance;
    }

    public BankAccount deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма пополнения должна быть положительной");
        }
        this.balance += amount;
        return this;
    }

    public BankAccount withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма снятия должна быть положительной");
        }
        if (amount > this.balance) {
            throw new IllegalArgumentException("Недостаточно средств");
        }
        this.balance -= amount;
        return this;
    }

    public String getAccountInfo() {
        return "Владелец: " + owner + ", Баланс: " + balance;
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("Иван Иванов", 1000.0);
        account.deposit(500.0).withdraw(200.0);
        System.out.println(account.getAccountInfo());
    }
}
