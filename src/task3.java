import java.util.Scanner;

public class task3 {

    public static int sum(int b, int n) {
        if (n == 0) return 1;
        return power(b, n) + sum(b, n - 1);
    }

    public static int power(int b, int n) {
        if (n == 0) return 1;
        return b * power(b, n - 1);
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int b = scanner.nextInt();
        int n = scanner.nextInt();
        int result = sum(b, n);
        System.out.println(result);
    }
}

/*
complexity: O(n^2)
sum() is called n times, each time power() runs in O(n)
*/