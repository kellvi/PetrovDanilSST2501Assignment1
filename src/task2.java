import java.util.Scanner;

public class task2 {

    public static int sum(int[] arr, int n) {
        if (n == 0) return 0;
        return arr[n - 1] + sum(arr, n - 1);
    }
}

/*
complexity: O(n)
each recursive call processes one element, total n calls
*/
