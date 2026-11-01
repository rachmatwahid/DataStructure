import java.util.ArrayList;
import java.util.Iterator;

public class LearnArrayList {
    static void main() {

        ArrayList<String> names = new ArrayList<>();
        names.add("John");
        names.add("Jane");
        names.add("Joe");

        System.out.println(names.get(2));

        System.out.println(names);

        for (String name:names) {
            System.out.println("Hi " + name);
        }

        Iterator<String> iterator = names.iterator();;
        while (iterator.hasNext()) {
            System.out.println("Halo, " + iterator.next());
        }
    }
}
