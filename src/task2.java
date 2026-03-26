import java.util.Scanner;

public class task2 {

    public static int sum(int[] arr, int n) {
        if (n == 0) return 0;
        return arr[n - 1] + sum(arr, n - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }
        int result = sum(arr, size);
        System.out.println(result);
    }
}

/*
complexity: O(n)
each recursive call processes one element, total n calls
*/