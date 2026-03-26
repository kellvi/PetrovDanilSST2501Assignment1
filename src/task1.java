import java.util.Scanner;

public class task1 {

    public static int sum(int n) {
        if (n == 1) return 1;
        return n * n + sum(n - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int result = sum(n);
        System.out.println(result);
    }
}

/*
complexity: O(n)
function calls itself n times and each call does constant work
*/