/**
 * Represents a String as a singly linked list of CharacterNodes,
 * one node per character (spaces included).
 */
public class StringList {

    private CharacterNode first;   // first node, or null when the list is empty

    /** Creates an empty list. */
    public StringList() {
        first = null;
    }

    /** Creates one node per character of text, in the same order. */
    public StringList(String text) {
        first = null;
        if (text == null || text.isEmpty()) {
            return;
        }
        first = new CharacterNode(text.charAt(0));
        CharacterNode last = first;
        for (int i = 1; i < text.length(); i++) {
            CharacterNode newNode = new CharacterNode(text.charAt(i));
            last.setNext(newNode);   // link the new node after the current last node
            last = newNode;          // the new node becomes the last node
        }
    }

    /** Returns the number of nodes in the list. */
    public int length() {
        int count = 0;
        CharacterNode current = first;
        while (current != null) {
            count++;
            current = current.getNext();
        }
        return count;
    }

    /** Returns the 0-based index of the first x, or -1 if x is not found. */
    public int indexOf(char x) {
        int index = 0;
        CharacterNode current = first;
        while (current != null) {
            if (current.getData() == x) {
                return index;
            }
            index++;
            current = current.getNext();
        }
        return -1;
    }

    /** Changes every occurrence of s to d (changes data, not links). */
    public void replace(char s, char d) {
        CharacterNode current = first;
        while (current != null) {
            if (current.getData() == s) {
                current.setData(d);
            }
            current = current.getNext();
        }
    }

    /** Returns how many times x occurs in the list. */
    public int charCount(char x) {
        int count = 0;
        CharacterNode current = first;
        while (current != null) {
            if (current.getData() == x) {
                count++;
            }
            current = current.getNext();
        }
        return count;
    }

    /** Returns a normal Java String with all the characters in the list. */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        CharacterNode current = first;
        while (current != null) {
            sb.append(current.getData());
            current = current.getNext();
        }
        return sb.toString();
    }

    /** Tests for Part B5. */
    public static void main(String[] args) {
        System.out.println("=== Test 1: CharacterNode ===");
        CharacterNode node = new CharacterNode('Z');
        System.out.println("Node data: " + node.getData());
        System.out.println("Node next is null: " + (node.getNext() == null));

        System.out.println("\n=== Test 2: Empty constructor ===");
        StringList empty = new StringList();
        System.out.println("toString(): \"" + empty + "\"");
        System.out.println("length(): " + empty.length() + " (expected 0)");
        System.out.println("indexOf('a'): " + empty.indexOf('a') + " (expected -1)");

        System.out.println("\n=== Test 3: String constructor ===");
        StringList list = new StringList("Hello World");
        System.out.println("toString(): \"" + list + "\" (expected \"Hello World\")");
        System.out.println("length(): " + list.length() + " (expected 11, the space counts)");

        System.out.println("\n=== Test 4: indexOf() ===");
        System.out.println("indexOf('W'): " + list.indexOf('W') + " (expected 6, found)");
        System.out.println("indexOf('o'): " + list.indexOf('o') + " (expected 4, first match)");
        System.out.println("indexOf(' '): " + list.indexOf(' ') + " (expected 5, space)");
        System.out.println("indexOf('z'): " + list.indexOf('z') + " (expected -1, not found)");

        System.out.println("\n=== Test 5: charCount() ===");
        System.out.println("charCount('l'): " + list.charCount('l') + " (expected 3)");
        System.out.println("charCount('o'): " + list.charCount('o') + " (expected 2)");
        System.out.println("charCount('x'): " + list.charCount('x') + " (expected 0)");

        System.out.println("\n=== Test 6: replace() with repeated characters ===");
        list.replace('l', 'L');
        System.out.println("After replace('l', 'L'): \"" + list + "\" (expected \"HeLLo WorLd\")");
        System.out.println("charCount('L'): " + list.charCount('L') + " (expected 3)");
        System.out.println("length(): " + list.length() + " (expected 11, no nodes added or removed)");
        list.replace('q', 'Q');
        System.out.println("After replace('q', 'Q'): \"" + list + "\" (no change expected)");
    }
}
