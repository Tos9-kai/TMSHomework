package homework9.task1;

public class Tiger extends Animal {
    @Override
    public void voice() {
        System.out.println("Тигр рычит");
    }

    @Override
    public void eat(String food) {
        if ("Meat".equalsIgnoreCase(food)) {
            System.out.println("Тигр любит есть мясо");
        } else {
            System.out.println("Тигр не доволен, что вы его кормите: " + food);
        }
    }
}
