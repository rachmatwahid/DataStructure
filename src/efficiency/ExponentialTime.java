package efficiency;

public class ExponentialTime {
    public static void main(String[] args) {
        getTime(10);
        getTime(20);
        getTime(25); // careful!
    }

    public static long fib(int n) {
        if (n <= 1) return n;
        return fib(n - 1) + fib(n - 2);
    }

    public static void getTime(int n) {
        long start = System.currentTimeMillis();
        fib(n);
        long end = System.currentTimeMillis();

        System.out.println("O(2^n) time for n = " + n + ": " + (end - start) + " ms");
    }
}
