import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Введите длину последовательности: ");
        int c = scan.nextInt();

        if (c < 2) {
            System.out.println("Длина последовательности должна быть минимум 2");
            return;
        }

        int[] numm = new int[c];
        for (int i = 0; i < c; i++) {
            numm[i] = rand.nextInt(10000) + 1;
        }

        System.out.println("Сгенерированная последовательность:");
        System.out.println(Arrays.toString(numm));

        int minEl = Integer.MAX_VALUE;
        for (int num : numm) {
            if (num < minEl) {
                minEl = num;
            }
        }

        int count = 0;
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < numm.length - 1; i++) {
            int a = numm[i];
            int b = numm[i + 1];

            if (a % 16 == minEl || b % 16 == minEl) {
                count++;
                int sum = a + b;
                if (sum > maxSum) {
                    maxSum = sum;
                }
            }
        }

        if (count == 0) {
            System.out.println("Подходящих пар нет");
        } else {
            System.out.println("Количество пар: " + count);
            System.out.println("Макс сумма: " + maxSum);
        }
    }
}