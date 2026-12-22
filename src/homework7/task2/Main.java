package homework7.task2;

public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle(10);
        Rectangle rectangle = new Rectangle(10, 15);
        Rectangle rectangle1 = new Rectangle(20, 30);
        Triangle triangle = new Triangle(10, 10,15);
        Triangle triangle1 = new Triangle(5, 5,5);

        Figure[] figures = {circle, rectangle, rectangle1, triangle, triangle1};
        double sumPerimeter = 0;
        for (Figure figure : figures) {
           sumPerimeter += figure.calculatePerimeter();
        }
        System.out.println("Сумма периметра всех фигур в массиве: " + sumPerimeter);
        double sumArea = 0;
        for (Figure figure : figures) {
            sumArea += figure.calculateArea();
        }
        System.out.println("Сумма площади всех фигур в массиве: " + sumArea);
    }
}
