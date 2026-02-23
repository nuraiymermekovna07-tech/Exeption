public class BankCard extends RuntimeException {

    private String ownerName;
    private double balance;

    public BankCard(String message, String ownerName, double balance) {
        super(message);
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public void withdraw(double amount) throws RuntimeException {

        if (amount <= 0) {
            throw new IllegalArgumentException("Недостаточно средств");
        } else if (amount > balance) {
            throw new UnsufficentFundsExeption(amount - balance);
        } else
            balance -= amount;
        System.out.println("Снято: " + amount);
        System.out.println("Остаток: " + balance);

    }
    public double getBalance(){
        return balance;
    }
}




