package homework2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = 0;
        while (number != 6) {
            System.out.println("Введите номер задания 1-5 (для завершения программы введите 6):");
            number = scanner.nextInt();
            switch (number) {
                case 1 -> {
                    System.out.println("Введите число для проверки:");
                    int number1 = scanner.nextInt();
                    task1(number1);
                }
                case 2 -> {
                    System.out.println("Введите температуру для проверки:");
                    int number2 = scanner.nextInt();
                    task2(number2);
                }
                case 3 -> task3();
                case 4 -> task4();
                case 5 -> {
                    System.out.println("Введите любое целое положительное число");
                    boolean chek = true;
                    while (chek) {
                        int number3 = scanner.nextInt();
                        if (number3 > 0) {
                            chek = false;
                            task5(number3);
                        } else {
                            System.out.println("Неверный ввод: введите любое целое положительное число");
                        }
                    }
                }
            }
        }
        scanner.close();
        System.out.println("Программа завершена");
    }

    private static void task1(int number) {
        if (number % 2 == 0) {
            System.out.println("Число: " + number + " - четное");
        } else {
            System.out.println("Число: " + number + " - нечетное");
        }
    }

    private static void task2(int t) {
        if (t > -5) {
            System.out.println("Warm");
        } else if (t > -20) {
            System.out.println("Normal");
        } else {
            System.out.println("Cold");
        }

    }

    private static void task3() {
        System.out.println("Задание 3:");
        for (int i = 10; i < 21; i++) {
            System.out.println(i * i);
        }
    }

    private static void task4() {
        System.out.println("Задание 4:");
        int number = 0;
        while (number != 98) {
            number += 7;
            System.out.println(number);
        }
    }

    private static void task5(int input) {
        int number = 1;
        int startSum = 1;
        while (number != input) {
            startSum = startSum + ++number;
            System.out.println(startSum);
        }

    }
}
