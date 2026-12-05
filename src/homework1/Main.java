package homework1;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1");
        int b = 2;
        int c = 4;
        int a = 4 * (b + c - 1) / 2;
        System.out.println(a);

        System.out.println("Задача 2");
        int n = 26;
        a = n / 10;
        System.out.println(a);
        b = n % 10;
        System.out.println(b);
        c = a + b;
        System.out.println(c);

        System.out.println("Задача 3");
        n = 126;
        a = n / 100;
        System.out.println(a);
        b = (n / 10) % 10;
        System.out.println(b);
        c = n % 10;
        System.out.println(c);
        int d = a + b + c;
        System.out.println(d);

        System.out.println("Задача 4");
        double i = 5.4;
        double g = i * 10;
        System.out.println(g);
        a = (int) g % 10;
        System.out.println(a);
        int f = (a >= 5) ? (int) i + 1 : (int) i;
        System.out.println(f);

        System.out.println("Задача 5");
        a = 21;
        b = 8;
        i = (double) a / b;
        System.out.println(i);

        System.out.println("Задача 6");
        a = 1;
        b = 2;
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("a: " + a + "\nb: " + b);
    }
}
