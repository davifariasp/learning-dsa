package dsa.datastructures.linkedlist;

import java.util.NoSuchElementException;
import java.util.Optional;

/**
 * Lista duplamente encadeada: cada nó conhece o próximo e o anterior.
 *
 * <pre>
 *         head                 tail
 * null <- [1] <-> [2] <-> [3] -> null
 * </pre>
 *
 * Complexidade:
 * addHead, removeHead, addTail e removeTail O(1); indexOf O(n); reverse O(n).
 */
public class DoublyLinkedList {

    private DoublyNode head;
    private DoublyNode tail;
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

    public int getTail() {
        if (isEmpty()) {
            throw new NoSuchElementException("A lista está vazia");
        }
        return tail.getValue();
    }

    public void addHead(int value) {
        DoublyNode node = new DoublyNode(value);

        if (isEmpty()) {
            tail = node;
        } else {
            node.setNext(head);
            head.setPrev(node);
        }

        head = node;
        size++;
    }

    public void addTail(int value) {
        DoublyNode node = new DoublyNode(value);

        if (isEmpty()) {
            head = node;
        } else {
            node.setPrev(tail);
            tail.setNext(node);
        }

        tail = node;
        size++;
    }

    public int removeHead() {
        if (isEmpty()) {
            throw new NoSuchElementException("A lista está vazia");
        }

        DoublyNode removed = head;
        head = head.getNext();
        removed.setNext(null);
        size--;

        if (isEmpty()) {
            tail = null;
        } else {
            head.setPrev(null);
        }

        return removed.getValue();
    }

    public int removeTail() {
        if (isEmpty()) {
            throw new NoSuchElementException("A lista está vazia");
        }

        // Com o ponteiro "prev" não é preciso percorrer a lista.
        DoublyNode removed = tail;
        tail = tail.getPrev();
        removed.setPrev(null);
        size--;

        if (isEmpty()) {
            head = null;
        } else {
            tail.setNext(null);
        }

        return removed.getValue();
    }

    /**
     * Retorna a posição (a partir de 0) da primeira ocorrência de value,
     * ou Optional.empty() se ele não estiver na lista.
     */
    public Optional<Integer> indexOf(int value) {
        DoublyNode current = head;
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

    /** Inverte a lista no lugar trocando next e prev de cada nó, em O(n). */
    public void reverse() {
        DoublyNode current = head;

        while (current != null) {
            DoublyNode next = current.getNext();
            current.setNext(current.getPrev());
            current.setPrev(next);
            current = next;
        }

        DoublyNode oldHead = head;
        head = tail;
        tail = oldHead;
    }

    public void showList() {
        System.out.println(this);
    }

    /** Percorre a lista de trás para frente usando os ponteiros prev. */
    public void showListBackward() {
        StringBuilder sb = new StringBuilder("null");
        DoublyNode current = tail;

        while (current != null) {
            sb.append(" <- ").append(current.getValue());
            current = current.getPrev();
        }

        System.out.println(sb);
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "null";
        }

        StringBuilder sb = new StringBuilder("null <- ");
        DoublyNode current = head;

        while (current != null) {
            sb.append(current.getValue());
            if (current.getNext() != null) {
                sb.append(" <-> ");
            }
            current = current.getNext();
        }

        return sb.append(" -> null").toString();
    }
}
