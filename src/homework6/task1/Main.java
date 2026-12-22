package homework6.task1;

public class Main {
    public static void main(String[] args) {
        CreditCard card1 = new CreditCard(202678958, 1000);
        CreditCard card2 = new CreditCard(202656795, 5000);
        CreditCard card3 = new CreditCard(202689635, 7050);

        card1.topUpBalance(5000);
        card2.topUpBalance(2500);
        card3.withdrawMoney(5000);

        card1.printInfo();
        card2.printInfo();
        card3.printInfo();
    }
}
