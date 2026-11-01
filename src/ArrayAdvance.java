public class ArrayAdvance {
    static void main() {
        int[] gradesClassA = {76, 55, 89};
        int[] gradesClassB = gradesClassA;

        for (int i = 0; i < gradesClassA.length; i++) {
            System.out.print(gradesClassA[i] + ",");
        }
        System.out.println();
        for (int i = 0; i < gradesClassB.length; i++) {
            System.out.print(gradesClassB[i] + ",");
        }
        System.out.println();

        gradesClassA[0] = 0; gradesClassA[1] = 0; gradesClassA[2] = 0;

        for (int i = 0; i < gradesClassB.length; i++) {
            System.out.print(gradesClassB[i] + ",");
        }
        System.out.println();

        // Copy Array
        // Method #1

        int[] ageA = {17, 19, 20};
        int[] ageB = new int[ageA.length];
        for (int i = 0; i < ageA.length; i++) {
            ageB[i] = ageA[i];
        }
        ageA[0] = 0; ageA[1] = 0; ageA[2] = 0;
        for (int i = 0; i < ageB.length; i++) {
            System.out.print(ageB[i] + ",");
        }
        System.out.println();

        // Method #2
        int[] heightA = {160, 172, 150};
        int[] heightB = new int[heightA.length];
        System.arraycopy(heightA, 0, heightB, 0, heightA.length);
        for (int i = 0; i < heightB.length; i++) {
            System.out.print(heightB[i] + ",");
        }
        System.out.println();
        int[] prices = {150000, 100000, 250000};
        cetakArrayInt(prices);
    }

    static void cetakArrayInt(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + ",");
        }
        System.out.println();
    }
}
