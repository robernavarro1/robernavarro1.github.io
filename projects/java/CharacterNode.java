/**
 * One node of a singly linked list that stores a single character.
 */
public class CharacterNode {

    private char data;            // the character stored in this node
    private CharacterNode next;   // reference to the next node (null if this is the last one)

    public CharacterNode(char data) {
        this.data = data;
        this.next = null;
    }

    public CharacterNode(char data, CharacterNode next) {
        this.data = data;
        this.next = next;
    }

    public char getData() {
        return data;
    }

    public void setData(char data) {
        this.data = data;
    }

    public CharacterNode getNext() {
        return next;
    }

    public void setNext(CharacterNode next) {
        this.next = next;
    }
}
