/**
 * B5: prints a word one character per line using ArrayQueue<Character>.
 */
public class CharacterQueueDemo {

    public static void main(String[] args) {
        printOneCharacterPerLine("CAT");
        System.out.println("-----");
        printOneCharacterPerLine("Dominican");   // another word (30 characters or fewer)
    }

    public static void printOneCharacterPerLine(String text) {
        ArrayQueue<Character> characters = new ArrayQueue<Character>();

        // First loop: store each character, first to last
        for (int i = 0; i < text.length(); i++) {
            characters.add(text.charAt(i));
        }

        // Second loop: remove and print until the queue is empty
        while (!characters.isEmpty()) {
            System.out.println(characters.remove());
        }
    }
}
