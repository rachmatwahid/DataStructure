package efficiency;

public class FactorialTime {
    public static void main(String[] args) {
        getTime(6);
        getTime(7);
        getTime(8);
    }

    public static void permute(String s, String answer) {
        if (s.length() == 0) return;

        for (int i = 0; i < s.length(); i++) {
            permute(s.substring(0, i) + s.substring(i + 1), answer + s.charAt(i));
        }
    }

    public static void getTime(int n) {
        String s = "abcdefghi".substring(0, n); // take first n chars

        long start = System.currentTimeMillis();
        permute(s, "");
        long end = System.currentTimeMillis();

        System.out.println("O(n!) time for n = " + n + ": " + (end - start) + " ms");
    }
}
