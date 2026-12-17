package dsa.datastructures.linkedlist;

import java.util.NoSuchElementException;
import java.util.Optional;

/**
 * Lista simplesmente encadeada: cada nó conhece apenas o próximo.
 *
 * <pre>
 * head                     tail
 *  [1] -> [2] -> [3] -> null
 * </pre>
 *
 * Complexidade:
 * addHead O(1), removeHead O(1), addTail O(1) (graças ao ponteiro tail),
 * removeTail O(n) (é preciso percorrer até o penúltimo nó), indexOf O(n), reverse O(n).
 */
public class SinglyLinkedList {

    private SinglyNode head;
    private SinglyNode tail;
    private int size;

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int getHead() {
        if (isEmpty()) {
            throw new NoSuchElementException("A lista está vazia");
        }
        return head.getValue();
    }

    public SinglyNode getHeadNode() {
        if (isEmpty()) {
            throw new NoSuchElementException("A lista vazia");
        }
        return head;
    }

    public int getTail() {
        if (isEmpty()) {
            throw new NoSuchElementException("A lista está vazia");
        }
        return tail.getValue();
    }

    public void addHead(int value) {
        SinglyNode node = new SinglyNode(value);

        if (isEmpty()) {
            tail = node;
        } else {
            node.setNext(head);
        }

        head = node;
        size++;
    }

    public void addTail(int value) {
        SinglyNode node = new SinglyNode(value);

        if (isEmpty()) {
            head = node;
        } else {
            tail.setNext(node);
        }

        tail = node;
        size++;
    }

    public int removeHead() {
        if (isEmpty()) {
            throw new NoSuchElementException("A lista está vazia");
        }

        SinglyNode removed = head;
        head = head.getNext();
        removed.setNext(null);
        size--;

        if (isEmpty()) {
            tail = null;
        }

        return removed.getValue();
    }

    public int removeTail() {
        if (isEmpty()) {
            throw new NoSuchElementException("A lista está vazia");
        }

        SinglyNode removed = tail;

        if (head == tail) {
            head = null;
            tail = null;
        } else {
            // Sem ponteiro "prev": é preciso andar até o penúltimo nó.
            SinglyNode current = head;
            while (current.getNext() != tail) {
                current = current.getNext();
            }
            current.setNext(null);
            tail = current;
        }

        size--;
        return removed.getValue();
    }

    public Optional<Integer> indexOf(int value) {
        SinglyNode current = head;
        int index = 0;

        while (current != null) {
            if (current.getValue() == value) {
                return Optional.of(index);
            }
            current = current.getNext();
            index++;
        }

        return Optional.empty();
    }

    public void reverse() {
        SinglyNode previous = null;
        SinglyNode current = head;
        tail = head;

        while (current != null) {
            SinglyNode next = current.getNext();
            current.setNext(previous);
            previous = current;
            current = next;
        }

        head = previous;
    }

    public void showList() {
        System.out.println(this);
    }

    public SinglyNode findMiddle(){
        if (isEmpty()) {
            return null;
        }

        SinglyNode slow = head;
        SinglyNode fast = head;

        while(fast != null && fast.getNext() != null){
            slow = slow.getNext();
            fast = fast.getNext().getNext();
        }

        return slow;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        SinglyNode current = head;

        while (current != null) {
            sb.append(current.getValue()).append(" -> ");
            current = current.getNext();
        }

        return sb.append("null").toString();
    }
}
