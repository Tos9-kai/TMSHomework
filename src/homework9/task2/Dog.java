package homework9.task2;

public class Dog {
    private String name;
    private double weight;

    private Dog (String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    public void voice() {
        System.out.println("Собака делает: гав-гав");
    }

    public void eat(String food) {
        if ("Feed".equalsIgnoreCase(food)) {
            System.out.println("Собака любит есть корм");
        } else {
            System.out.println("Собака не довольна, что вы ее кормите: " + food);
        }
    }

}
