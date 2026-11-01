public class SingleDimensionArray {
    public static void main(String[] args) {

        // Creating Array
        boolean[] genderIsMale = new boolean[3];
        genderIsMale[0] = true;
        genderIsMale[1] = false;
        genderIsMale[2] = true;

        // Array Initializer
        String[] names = {"Donny", "Andy", "Sheila"};
        int[] ages = {18, 20, 19};
        float[] grades = {3.2f, 3.75f, 4.0f};

        // Access elements
        String thirdName = names[2];
        System.out.println(thirdName);

        // Change element
        ages[0] = 19;
        System.out.println(ages[0]);

        // Access all elements
        for (float grade : grades) {
            System.out.println(grade);
        }
    }


}
