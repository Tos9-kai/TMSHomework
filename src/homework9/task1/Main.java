package homework9.task1;

public class Main {
    public static void main(String[] args) {
        Animal dog = new Dog();
        Animal rabbit = new Rabbit();
        Animal tiger = new Tiger();

        dog.voice();
        dog.eat("feed");
        dog.eat("meat");

        tiger.voice();
        tiger.eat("meat");
        tiger.eat("grass");

        rabbit.voice();
        rabbit.eat("grass");
        rabbit.eat("meat");
    }
}
