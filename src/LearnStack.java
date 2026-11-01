import java.util.Stack;

public class LearnStack {
    static void main() {
        // ============
        // Stack Basics
        // ============

        // Create a Stack
        Stack<String> books = new Stack<>();
        // Put an element on top of Stack
        books.push("Harry Potter and The Sorcerers Stone");
        books.push("Don Quixote");
        books.push("A Tale of Two Cities");
        books.push("One Piece");
        books.push("Naruto");
        // Access top element
        System.out.println(books.peek());
        // Pick up top element
        String topBook = books.pop();
        System.out.println("I pick up " + topBook + " from the stack of book");
        System.out.println(books.peek());
        // Search element
        int searchResult = books.search("Harry Potter and The Sorcerers Stone");
        System.out.println("Harry Potter book is in position " + searchResult);
        // Access all elements
        for (String book:books) {
            System.out.print(book + ", ");
        }
        System.out.println();

        // ========
        // Exercise
        // ========

        // 1. Create a stack of DVDs
        // 2. Put DVDs: Terminator, Transformer, Resident Evil, Spider-Man, Avatar
        // 3. If there is Transformer in stack, delete
        // 4. Take out top DVD
        // 5. Show all remaining DVDs

        // ========================
        // Reverse text using Stack
        // ========================

        // Create a Stack of char type
        Stack<Character> stack = new Stack<>();
        String text = "Informatika";
        // Put each character from text into Stack
        for (char c:text.toCharArray()) {
            stack.push(c);
        }
        // Prepare StringBuilder for reversed text result
        StringBuilder reversedText = new StringBuilder();
        // Put each character into StringBuilder
        while (!stack.isEmpty()) {
            reversedText.append(stack.pop());
        }
        System.out.println(reversedText.toString());

    }
}
