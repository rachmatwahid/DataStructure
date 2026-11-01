package efficiency;

public class CompareOnOn2 {
    public static void main(String[] args) {
        int n = 20000;
        linearTime(n);
        quadraticTime(2000);  // smaller n to avoid long waiting
    }

    // O(n)
    public static void linearTime(int n) {
        long start = System.currentTimeMillis();
        long k = 0;

        for (int i = 0; i < n; i++) {
            k++;
        }

        long end = System.currentTimeMillis();
        System.out.println("O(n) time for n=" + n + ": " + (end - start) + " ms");
    }

    // O(n^2)
    public static void quadraticTime(int n) {
        long start = System.currentTimeMillis();
        long k = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                k++;
            }
        }

        long end = System.currentTimeMillis();
        System.out.println("O(n^2) time for n=" + n + ": " + (end - start) + " ms");
    }
}
