package homework3;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите размер массива (простое целое число):");
        int arrayLength = scanner.nextInt();
        while (!isPrime(arrayLength)) {
            System.out.println("Неверное число. Введите простое число:");
            arrayLength = scanner.nextInt();
        }
        int[] array = new int[arrayLength];
        System.out.println("Введите 1, чтобы заполнить массивы через Math.random() \nВведите 2, чтобы заполнить массивы в ручную");
        int input = scanner.nextInt();
        switch (input) {
            case 1 -> {
                for (int i = 0; i < array.length; i++) {
                    array[i] = (int) (Math.random() * 100);
                }
            }
            case 2 -> {
                for (int i = 0; i < array.length; i++) {
                    System.out.println("Введите число для индекса " + i + ": ");
                    array[i] = scanner.nextInt();
                }
                System.out.println("Заполнение массива завершено");
            }
        }
        System.out.println("Итоговый массив: " + Arrays.toString(array));
        int number = 0;
        while (number != 8) {
            System.out.println("Введите номер задани (1-7, введите 8 для выхода)");
            number = scanner.nextInt();
            switch (number) {
                case 1 -> task1(array);
                case 2 -> {
                    int[] arrayMinMax = task2(array);
                    System.out.println("Максимальное значение: " + arrayMinMax[1]);
                    System.out.println("Минимальное значение: " + arrayMinMax[0]);
                }
                case 3 -> task3(array, task2(array));
                case 4 -> task4(array);
                case 5 -> task5(array);
                case 6 -> task6(array);
                case 7 -> {
                    System.out.println("Введите размер массива для задачи 7:");
                    int sizeArray = scanner.nextInt();
                            task7(sizeArray);
                        }
            }
        }
        scanner.close();
        System.out.println("Программа завершена");
    }

    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }

        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void task1(int[] array) {
        for (int a : array) {
            System.out.print(a + "; ");
        }
        System.out.println();
        for (int i = array.length - 1; i >= 0; i--) {
            System.out.print(array[i] + "; ");
        }
        System.out.println();
    }

    public static int[] task2(int[] array) {
        int max = array[0];
        int min = array[0];
        for (int a : array) {
            if (a > max) {
                max = a;
            }
        }
        for (int b : array) {
            if (b < min) {
                min = b;
            }
        }
        int[] arrayMinMax = {min, max};
        return arrayMinMax;
    }

    public static void task3(int[] array, int[] arrayMinMax) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == arrayMinMax[0]) {
                System.out.println("Индекс минимального числа: " + i);
                break;
            }
        }
        for (int i = 0; i < array.length; i++) {
            if (array[i] == arrayMinMax[1]) {
                System.out.println("Индекс максимального числа: " + i);
                break;
            }
        }
    }

    public static void task4(int[] array) {
        int count = 0;
        for (int a : array) {
            if (a == 0) {
                count++;
            }
        }
        System.out.println("Количество нулевых элементов: " + count);

        if (count == 0) {
            System.out.println("Нулевые элементы не найдены");
        }
    }

    public static void task5(int[] array) {
        int temp1;
        for (int i = 0; i < array.length / 2; i++) {
            temp1 = array[i];
            array[i] = array[array.length - 1 - i];
            array[array.length - 1 - i] = temp1;
        }
        System.out.println(Arrays.toString(array));
    }

    public static void task6(int[] array) {
        boolean checkIncrease = true;
        for (int i = 0; i < array.length - 1; i++) {
            if (array[i+1] < array[i]){
                checkIncrease = false;
                break;
            }
        }
        if (checkIncrease) {
            System.out.println("Массив является возрастающей последовательностью");
        } else {
            System.out.println("Массив не является возрастающей последовательностью");

        }
    }

    public static void task7(int size) {
        Random random = new Random();
        int[] array7 = new int [size];
        for (int i = 0; i < array7.length; i++) {
            array7[i] = random.nextInt(9);
        }
        System.out.println("Исходный массив: " + Arrays.toString(array7));
        for (int i = array7.length - 1; i >= 0; i--) {
            if (array7[i] < 9) {
            array7[i] = array7[i] + 1;
            break;
            } else if (array7[i] == 9) {
                array7[i] = 0;
            }
        }
        if (array7[0] == 0) {
            int[] arrayDestination = new int[size+1];
            arrayDestination [0] = 1;
            System.arraycopy(array7, 0, arrayDestination, 1, size);
            System.out.println("Исправленный массив: " + Arrays.toString(arrayDestination));
        } else {
            System.out.println("Исправленный массив: " + Arrays.toString(array7));
        }
    }
}
