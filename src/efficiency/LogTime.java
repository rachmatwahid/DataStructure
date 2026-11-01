package efficiency;

public class LogTime {
    static void main() {
        getTime(1_000_000);
        getTime(10_000_000);
        getTime(100_000_000);
    }
    public static void getTime(int n) {
        long startTime = System.currentTimeMillis();

        int left = 0;
        int right = n;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (mid == -1) break; // dummy condition
            right = mid - 1;
        }

        long endTime = System.currentTimeMillis();
        System.out.println("O(log n) time for n = " + n +
                " is " + (endTime - startTime) + " ms");
    }
}
