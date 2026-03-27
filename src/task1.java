import java.util.Scanner;

public class task1 {

    public static int sum(int n) {
        if (n == 1) return 1;
        return n * n + sum(n - 1);
    }
}

/*
complexity: O(n)
function calls itself n times and each call does constant work
*/
