package homework7.task1;

public class Main {
    public static void main(String[] args) {
        Accountant accountant = new Accountant("Бухгалтер");
        Director director = new Director("Директор");
        Worker worker = new Worker("Рабочий");

        accountant.printJobTitle();
        director.printJobTitle();
        worker.printJobTitle();
    }
}
