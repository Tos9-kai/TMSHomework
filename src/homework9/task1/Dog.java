package homework9.task1;

public class Dog extends Animal {
    @Override
    public void voice() {
        System.out.println("Собака делает: гав-гав");
    }

    @Override
    public void eat(String food) {
        if ("Feed".equalsIgnoreCase(food)) {
            System.out.println("Собака любит есть корм");
        } else {
            System.out.println("Собака не довольна, что вы ее кормите: " + food);
        }
    }
}
