package dsa.datastructures.linkedlist;

/**
 * Nó da {@link DoublyLinkedList}: guarda um valor e as referências para o próximo e o anterior.
 *
 * <pre>
 * null <- [prev | value | next] <-> [prev | value | next] -> null
 * </pre>
 */
public class DoublyNode {

    private final int value;
    private DoublyNode next;
    private DoublyNode prev;

    public DoublyNode(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public DoublyNode getNext() {
        return next;
    }

    public void setNext(DoublyNode next) {
        this.next = next;
    }

    public DoublyNode getPrev() {
        return prev;
    }

    public void setPrev(DoublyNode prev) {
        this.prev = prev;
    }
}
