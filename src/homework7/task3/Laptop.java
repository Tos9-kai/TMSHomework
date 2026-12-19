package homework7.task3;

public class Laptop implements Cloneable {
    private String brand;
    private double diagonal;
    private double price;

    public Laptop(String name, double diagonal, double price) {
        this.brand = name;
        this.diagonal = diagonal;
        this.price = price;
    }

    public void setPrice (double price) {
        this.price = price;
    }

    public void printInfo () {
        System.out.println("Ноутбук " + this.brand + "\nдиагональ: " + this.diagonal + "\nцена: " + this.price + " $");
    }

    @Override
    public Laptop clone() {
        try {
            return (Laptop) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

}
