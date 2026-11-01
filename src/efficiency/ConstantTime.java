package efficiency;

public class ConstantTime {
    public static void main(String[] args) {
        getTime(100);
        getTime(1000);
        getTime(10000);
    }

    public static void getTime(int n) {
        long start = System.currentTimeMillis();

        int x = n * 5;  // O(1) work

        long end = System.currentTimeMillis();
        System.out.println("O(1) time for n = " + n + ": " + (end - start) + " ms");
    }
}
