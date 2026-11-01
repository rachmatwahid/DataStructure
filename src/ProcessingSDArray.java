import java.util.Random;

public class ProcessingSDArray {
    public static void main(String[] args) {
        int[] myArray = new int[10];
        Random random = new Random();
        for (int i = 0; i < myArray.length; i++){
            myArray[i] = random.nextInt(9);
        }

        // Print all elements
        for (int i = 0; i < myArray.length; i++){
            System.out.print(myArray[i] + ", ");
        }

        // Sum all elements
        int total = 0;
        for (int i = 0; i < myArray.length; i++){
            total += myArray[i];
        }
        System.out.println();
        System.out.println("Total " + total);

        // Find largest element
        int max = 0;
        for (int i = 0; i < myArray.length; i++){
            if (myArray[i] > max) max = myArray[i];
        }
        System.out.println("Max " + max);

        // Find index largest element
        int maxIndex = 0;
        for (int i = 0; i < myArray.length; i++){
            if (myArray[i] > max) max = myArray[i];
            maxIndex = i;
        }
        System.out.println("Max index " + maxIndex);

        // Random shuffling
        for (int i = 0; i < myArray.length - 1; i++){
            // Generate random index j
            int j = (int) (Math.random() * myArray.length);
            // Swap index between i and j
            int temp = myArray[i];
            myArray[i] = myArray[j];
            myArray[j] = temp;
        }
        for (int i = 0; i < myArray.length; i++){
            System.out.print(myArray[i] + ", ");
        }
        System.out.println();
        // Shift Elements
        int temp = myArray[0];
        for (int i = 1; i < myArray.length; i++) {
            myArray[i - 1] = myArray[i];
        }
        myArray[myArray.length - 1] = temp;
        for (int i = 0; i < myArray.length; i++){
            System.out.print(myArray[i] + ", ");
        }
    }
}
