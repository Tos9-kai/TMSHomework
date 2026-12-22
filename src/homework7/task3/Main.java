package homework7.task3;

public class Main {
    public static void main(String[] args) {
        Laptop laptop1 = new Laptop("HP", 16, 1000);
        Laptop laptop2 = laptop1.clone();

        laptop1.printInfo();

        System.out.println("Копия laptop1 -> laptop2:");
        laptop2.printInfo();

        laptop1.setPrice(1500);
        laptop1.printInfo();
        laptop2.printInfo();

        System.out.println(laptop1 == laptop2);
    }
}
