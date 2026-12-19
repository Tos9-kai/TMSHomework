package homework6.task2;

public class ATM {
    private int count20;
    private int count50;
    private int count100;

    public ATM(int count20, int count50, int count100) {
        this.count20 = count20;
        this.count50 = count50;
        this.count100 = count100;
    }

    public void printInfo() {
        System.out.println("В АТМ находится: ");
        System.out.println(this.count20 + " купюр номиналом - 20");
        System.out.println(this.count50 + " купюр номиналом - 50");
        System.out.println(this.count100 + " купюр номиналом - 100");
    }

    public void refill(int count20, int count50, int count100) {
        this.count20 += count20;
        this.count50 += count50;
        this.count100 += count100;
        System.out.println("Внесенная сумма: " + (count20 * 20 + count50 * 50 + count100 * 100));
        System.out.println("Внесено " + count20 + " купюр номиналом - 20");
        System.out.println("Внесено " + count50 + " купюр номиналом - 50");
        System.out.println("Внесено " + count100 + " купюр номиналом - 100");
    }

    public boolean withdraw(int amount) {
        int sum = count100 * 100 + count50 * 50 + count20 * 20;
        int sumCount100 = 0;
        int sumCount50 = 0;
        int sumCount20 = 0;
        int total = 0;
        boolean found = false;
        if (sum < amount || amount <= 0) {
            System.out.println("В банкомате недостаточно средств");
            return false;
        }
        for (int i = count100; i >= 0; i--) {
            total = i * 100;
            sumCount100 = i;
            if (total == amount) {
                found = true;
            }
            if (!found) {
                for (int j = count50; j >= 0; j--) {
                    total = i * 100 + j * 50;
                    sumCount50 = j;
                    if (total == amount) {
                        found = true;
                    }
                    if (!found) {
                        for (int k = count20; k >= 0; k--) {
                            total = i * 100 + j * 50 + k * 20;
                            sumCount20 = k;
                            if (total == amount) {
                                found = true;
                                break;
                            }
                        }
                    }
                    if (found) {
                        break;
                    }
                }
            }
            if (found) {
                break;
            }
        }

        if (found) {
            System.out.println("Выдано: " + amount);
            System.out.println("Выдано купюр номиналом - 100: " + sumCount100 + " шт.");
            System.out.println("Выдано купюр номиналом - 50: " + sumCount50 + " шт.");
            System.out.println("Выдано купюр номиналом - 20: " + sumCount20 + " шт.");
            this.count100 -= sumCount100;
            this.count50 -= sumCount50;
            this.count20 -= sumCount20;
            return true;
        } else {
            System.out.println("Недостаточно купюр");
            return false;
        }
    }
}

