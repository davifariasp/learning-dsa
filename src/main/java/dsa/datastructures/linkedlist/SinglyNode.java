package dsa.datastructures.linkedlist;

/**
 * Nó da {@link SinglyLinkedList}: guarda um valor e a referência para o próximo nó.
 *
 * <pre>
 * [value | next] -> [value | next] -> null
 * </pre>
 */
public class SinglyNode {

    private final int value;
    private SinglyNode next;

    public SinglyNode(int value) {
        this.value = value;
    }

    /** Nó sem valor relevante, útil como sentinela (por exemplo no merge do Merge Sort). */
    public SinglyNode() {
        this(0);
    }

    public int getValue() {
        return value;
    }

    public SinglyNode getNext() {
        return next;
    }

    public void setNext(SinglyNode next) {
        this.next = next;
    }
}
