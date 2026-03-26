import java.util.Scanner;

public class task4 {

    public static void reverse(int n, Scanner scanner) {
        if (n == 0) return;
        int x = scanner.nextInt();
        reverse(n - 1, scanner);
        System.out.print(x + " ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        reverse(n, scanner);
    }
}

/*
complexity: O(n)
one recursive call per number, total n calls.
*/