package homework8.task2;

import java.lang.reflect.Field;

public class Main {
    public static void main(String[] args) {
        Apple apple = new Apple();
        System.out.println("Значение поля color до рефлексии: ");
        apple.printInfo();
        try {
            Field field = Apple.class.getDeclaredField("color");
            field.setAccessible(true);
            field.set(apple, (String) "red");
        } catch (NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
        }

        System.out.println("Значение поля color после рефлексии: ");
        apple.printInfo();
    }
}
