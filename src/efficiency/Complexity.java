package efficiency;

public class Complexity {
    public static void main(String[] args) {
        constant(10000);
        linear(10000);
        quadratic(500);
        logarithmic(1000000);
        nlogn(100000);
    }

    // O(1)
    public static void constant(int n) {
        long start = System.currentTimeMillis();
        int x = n + 5;
        long end = System.currentTimeMillis();
        System.out.println("O(1): " + (end - start) + " ms");
    }

    // O(n)
    public static void linear(int n) {
        long start = System.currentTimeMillis();
        long k = 0;
        for (int i = 0; i < n; i++) k++;
        long end = System.currentTimeMillis();
        System.out.println("O(n): " + (end - start) + " ms");
    }

    // O(n^2)
    public static void quadratic(int n) {
        long start = System.currentTimeMillis();
        long k = 0;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                k++;
        long end = System.currentTimeMillis();
        System.out.println("O(n^2): " + (end - start) + " ms");
    }

    // O(log n)
    public static void logarithmic(int n) {
        long start = System.currentTimeMillis();
        int left = 1, right = n;
        while (left <= right) {
            int mid = (left + right) / 2;
            right = mid - 1;
        }
        long end = System.currentTimeMillis();
        System.out.println("O(log n): " + (end - start) + " ms");
    }

    // O(n log n)
    public static void nlogn(int n) {
        long start = System.currentTimeMillis();
        java.util.Arrays.sort(java.util.stream.IntStream.range(0, n).toArray());
        long end = System.currentTimeMillis();
        System.out.println("O(n log n): " + (end - start) + " ms");
    }
}
