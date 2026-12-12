package homework4;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int input = 0;
        while (input != 4) {
            System.out.println("Введите номер задания(1-3 или 4 чтобы завершить программу): ");
            input = scanner.nextInt();
            switch (input) {
                case 1 -> task1();
                case 2 -> task2();
                case 3 -> {
                    System.out.println("Введите число n: ");
                    int n = scanner.nextInt();
                    System.out.println("Введите число m: ");
                    int m = scanner.nextInt();
                    task3(n, m);
                }
            }
        }
        scanner.close();
        System.out.println("Программа завершена");
    }

    private static void task1() {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        int[][] array = new int[4][5];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = random.nextInt(50);
            }
        }
        System.out.println("Исходный массив: " + Arrays.deepToString(array));
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.println("Введите число чтобы добавить его к " + array[i][j]);
                array[i][j] = array[i][j] + scanner.nextInt();
            }
        }
        System.out.println("Итоговый массив: " + Arrays.deepToString(array));

        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                sum += array[i][j];
            }
        }
        System.out.println("Сумма всех чисел массивов: " + sum);
    }

    private static void task2() {
        String[][] chess = new String[8][8];
        for (int i = 0; i < chess.length; i++) {
            for (int j = 0; j < chess[i].length; j++) {
                if ((i + j) % 2 == 0) {
                    chess[i][j] = "W";
                } else {
                    chess[i][j] = "B";
                }
            }
        }
        for (String[] row : chess) {
            System.out.println(String.join(" ", row));
        }
    }

    private static void task3(int n, int m) {
        int[][] array = new int[n][m];
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (i % 2 == 0) {
                for (int j = 0; j < array[i].length; j++) {
                    array[i][j] = count++;
                }
            } else {
                for (int j = array[i].length - 1; j >= 0; j--) {
                    array[i][j] = count++;
                }
            }
        }
        for (int[] row : array) {
            for (int number : row) {
                System.out.printf("%3d", number);
            }
            System.out.println();
        }
    }
}
