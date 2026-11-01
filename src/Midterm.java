public class Midterm {
    static void main() {
        int[] array = {3,2,4,1,5};
        System.out.println(firstMethod(array));
        thirdMethod(array);
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
    }

    static int firstMethod(int[] list) {
        int indexMax = 0;
        int max = list[0];
        for (int i = 0; i < list.length; i++) {
            if (list[i] > max) {
                max = list[i];
                indexMax = i;
            }
        }
        return indexMax;
    }

    static void thirdMethod(int[] array) {
        for (int i = 0; i < array.length / 2; i++) {
            int temp = array[i];
            array[i] = array[array.length - i - 1];
            array[array.length - i - 1] = temp;
        }
    }
}
