package homework9.task2;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Main {
    public static void main(String[] args) {
        Dog dog = null;

        try {
            Class<Dog> dogTest = Dog.class;

            // Создаем экземпляр класса через рефлексию и вызываем методы непосредственно через него

            Class[] params = {String.class, double.class};
            Constructor<Dog> constructor = dogTest.getDeclaredConstructor(params);
            constructor.setAccessible(true);
            dog = constructor.newInstance("Sharik", 2.0);
            dog.voice();
            dog.eat("Feed");

            // Получаем методы через рефлексию и вызываем их
            Method voice = dogTest.getDeclaredMethod("voice");
            voice.invoke(dog);
            Method eat = dogTest.getDeclaredMethod("eat", String.class);
            eat.invoke(dog, "Feed");

        } catch (InstantiationException | IllegalAccessException | NoSuchMethodException |
                 InvocationTargetException e) {
            e.printStackTrace();
        }

    }
}
