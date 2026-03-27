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
}

/*
complexity: O(n^2)
sum() is called n times, each time power() runs in O(n)
*/
