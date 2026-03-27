import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("choose the task:");
        Scanner scanner = new Scanner(System.in);
        int task = scanner.nextInt();

        if (task == 1) {
            int n = scanner.nextInt();
            System.out.println(task1.sum(n));

        } else if (task == 2) {
            int size = scanner.nextInt();
            int[] arr = new int[size];

            for (int i = 0; i < size; i++) {
                arr[i] = scanner.nextInt();
            }
            System.out.println(task2.sum(arr, size));

        } else if (task == 3) {
            int b = scanner.nextInt();
            int n = scanner.nextInt();
            System.out.println(task3.sum(b, n));

        } else if (task == 4) {
            int n = scanner.nextInt();
            task4.reverse(n, scanner);

        } else {
            System.out.println("there is no such task");
        }
    }
}
