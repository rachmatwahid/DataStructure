package efficiency;

import java.util.Arrays;
import java.util.Random;

public class NLogN {
    public static void main(String[] args) {
        getTime(100000);
        getTime(200000);
        getTime(400000);
    }

    public static void getTime(int n) {
        Random rand = new Random();
        int[] arr = new int[n];

        // fill array
        for (int i = 0; i < n; i++) {
            arr[i] = rand.nextInt();
        }

        long start = System.currentTimeMillis();
        Arrays.sort(arr); // uses O(n log n)
        long end = System.currentTimeMillis();

        System.out.println("O(n log n) time for n = " + n +
                " is " + (end - start) + " ms");
    }
}
