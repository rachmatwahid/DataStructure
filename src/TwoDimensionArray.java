public class TwoDimensionArray {
    public static void main(String[] args) {

        // Declaring 2D Array
        int[][] empty2DArray;
        // Declaring + Size
        int[][] threeXTreeMatrix = new int[3][3];
        // Declaring + Initialization
        int[][] my2DArray = {
                {2, 4, 1},
                {9, 7, 6},
                {3, 8, 5}
        };

        // Access array values
        System.out.println(my2DArray[0][1]);

        // Change array values
        my2DArray[0][1] = 44;

        // Display array using loop
        for (int i = 0; i < my2DArray.length; i++) {
            for (int j = 0; j < my2DArray[i].length; j++) {
                System.out.print(my2DArray[i][j] + " ");
            }
            System.out.println();
        }

        // Get number of rows
        System.out.println(my2DArray.length);
        System.out.println(my2DArray[0].length);

        // Ragged Array or Jagged Array
        int[][] jaggedArray = {
                {1, 2},
                {3, 4, 5},
                {6}
        };

        // Display jagged array using loop
        for (int i = 0; i < jaggedArray.length; i++) {
            for (int j = 0; j < jaggedArray[i].length; j++) {
                System.out.print(jaggedArray[i][j] + " ");
            }
            System.out.println();
        }


    }

    static int secondMethod(int[][] jaggedArray) {
        int m = 0;
        for (int i = 0; i < jaggedArray.length; i++) {
            for (int j = 0; j < jaggedArray[i].length; j++) {
                m += jaggedArray[i][j];
            }
        }
        return m;
    }
}
