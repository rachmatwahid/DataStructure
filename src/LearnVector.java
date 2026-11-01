import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

public class LearnVector {
    static void main() {
        /* Vector
        - Have capacity, grows when is needed
        - Thread safe, synchronized
        - Legacy code
        */
        
        // Create Vector
        Vector<String> names = new Vector<>();

        // Add elements
        names.add("John");
        names.add("Joe");
        names.add("Jane");

        // Access all elements
        for (String name: names) { // using for each
            System.out.print(name + " ");
        }
        System.out.println();
        Iterator<String> iterator = names.iterator();
        while (iterator.hasNext()) { // using iterator
            System.out.print(iterator.next() + " ");
        }
        System.out.println();
        Enumeration<String> enumeration = names.elements();
        while (enumeration.hasMoreElements()) { // using enumeration
            System.out.print(enumeration.nextElement() + " ");
        }

        // Access single element
        System.out.println(names.get(0)); // by index
        System.out.println(names.getFirst()); // first element
        System.out.println(names.getLast()); // last element

        // Remove element
        names.remove(0); // by index
        names.remove("Jane"); // by value

        // Capacity management
        System.out.println(names.size()); // Check number of elements
        System.out.println(names.capacity()); // Check capacity
        names.ensureCapacity(10); // Set min capacity
        names.trimToSize(); // Trim to current size

        // Other method
        System.out.println(names.isEmpty()); // Check if it's empty
        System.out.println(names.indexOf("Joe")); // Get index of element
        String[] arrayNames = names.toArray(new String[0]); // Convert to array
    }
}
