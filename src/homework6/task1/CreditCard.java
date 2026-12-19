package homework6.task1;

public class CreditCard {
    private int accountNumber;
    private double accountBalance;

    public CreditCard(int accountNumber, double accountBalance) {
        this.accountNumber = accountNumber;
        this.accountBalance = accountBalance;
    }

    public void topUpBalance(double amountOfMoney) {
        this.accountBalance = this.accountBalance + amountOfMoney;
        System.out.println("Счёт: " + this.accountNumber + " пополнен на " + amountOfMoney);
    }

    public void withdrawMoney(double decrease) {
        this.accountBalance = this.accountBalance - decrease;
        System.out.println("Со счёта: " + this.accountNumber + " снято " + decrease);
    }

    public void printInfo() {
        System.out.println("Номер счета: " + accountNumber + " -----> Баланс счёта: " + accountBalance);
    }
}
