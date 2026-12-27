package homework9.task1;

public class Rabbit extends Animal {
    @Override
    public void voice() {
        System.out.println("Кролик делает: хрум-хрум");
    }

    @Override
    public void eat(String food) {
        if ("Grass".equalsIgnoreCase(food)) {
            System.out.println("Кролик любит есть травку");
        } else {
            System.out.println("Кролик не доволен, что вы его кормите: " + food);
        }
    }
}
