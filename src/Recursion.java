public class Recursion {
    static void main() {
        countDown(2);
        countUp(5);
        printMultiTimes("Hello", 3);

        System.out.println(factorial(4));
        System.out.println(sum(4));
        for (int i = 0; i < 10; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println(isPalindrome("noon"));
    }

    static void countDown(int number) {
        if (number > 0) {
            System.out.println("Countdown " + number);
            countDown(number - 1);
        }
    }

    static void countUp(int number) {
        if (number <= 0) {
            return;
        }
        countUp(number - 1);
        System.out.println("Count up " + number);
    }

    static int sum(int number) {
        if (number == 1) {
            return 1;
        } else {
            return number + sum(number - 1);
        }
    }

    static int factorial(int number) {
        if (number == 0 || number == 1) {
            return 1;
        } else {
            return number * factorial(number - 1);
        }
    }

    static int fibonacci(int number) {
        if (number == 0) {
            return 0;
        }
        if (number == 1) {
            return 1;
        }
        return fibonacci(number - 1) + fibonacci(number - 2);
    }

    static void printMultiTimes(String message, int times) {
        if (times >= 1) {
            System.out.println(message);
            printMultiTimes(message, times - 1);
        }
    }

    static boolean isPalindrome(String s) {
        if (s.length() <= 1) {
            return true;
        } else if (s.charAt(0) != s.charAt(s.length() - 1)) {
            return false;
        } else {
            return isPalindrome(s.substring(1, s.length() - 1));
        }
    }
}
