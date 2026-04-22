import java.util.*;

public class FactorialFibonacci {

    static int factCalls = 0;
    static int fibCalls = 0;
    static int fibDpCalls = 0;

    // Factorial
    static int factorial(int n) {
        factCalls++;
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    // Fibonacci (Naive)
    static int fibonacci(int n) {
        fibCalls++;
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Fibonacci DP
    static int fibonacciDP(int n, int memo[]) {
        fibDpCalls++;
        if (n <= 1) return n;
        if (memo[n] != -1) return memo[n];

        memo[n] = fibonacciDP(n - 1, memo) + fibonacciDP(n - 2, memo);
        return memo[n];
    }

    public static void main(String[] args) {

        int[] sizes = {5, 10};

        System.out.println("Name: RASHI YADAV");
        System.out.println("Roll No: 2401350003");

        for (int n : sizes) {
            factCalls = fibCalls = fibDpCalls = 0;

            factorial(n);
            fibonacci(n);

            int memo[] = new int[n + 1];
            Arrays.fill(memo, -1);
            fibonacciDP(n, memo);

            System.out.println("\nn = " + n);
            System.out.println("Factorial Calls: " + factCalls);
            System.out.println("Fibonacci Calls: " + fibCalls);
            System.out.println("Fibonacci DP Calls: " + fibDpCalls);
        }
    }
}