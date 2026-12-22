package homework6.task2;

public class Main {
    public static void main(String[] args) {
        ATM atm = new ATM(40, 20, 10);
        atm.printInfo();
        boolean check = atm.withdraw(900);
        if (check) {
            System.out.println("Операция выполнена успешно.");
        } else {
            System.out.println("Операция не выполнена.");
        }
        atm.printInfo();
        check = atm.withdraw(1500);
        if (check) {
            System.out.println("Операция выполнена успешно.");
        } else {
            System.out.println("Операция не выполнена.");
        }
        atm.printInfo();
        check = atm.withdraw(800);
        if (check) {
            System.out.println("Операция выполнена успешно.");
        } else {
            System.out.println("Операция не выполнена.");
        }
        atm.refill(10, 0, 5);
        atm.printInfo();
    }
}
