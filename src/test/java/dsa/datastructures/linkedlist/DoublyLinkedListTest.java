package dsa.datastructures.linkedlist;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class DoublyLinkedListTest {

    private DoublyLinkedList listOf(int... values) {
        DoublyLinkedList list = new DoublyLinkedList();
        for (int value : values) {
            list.addTail(value);
        }
        return list;
    }

    private String backward(DoublyLinkedList list) {
        PrintStream original = System.out;
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        try {
            list.showListBackward();
        } finally {
            System.setOut(original);
        }
        return out.toString().strip();
    }

    @Test
    void newListIsEmpty() {
        DoublyLinkedList list = new DoublyLinkedList();
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
        assertEquals("null", list.toString());
    }

    @Test
    void singleElementIsHeadAndTailWithoutCycle() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addTail(7);
        assertEquals(7, list.getHead());
        assertEquals(7, list.getTail());
        assertEquals("null <- 7 -> null", list.toString());
        assertEquals("null <- 7", backward(list));
    }

    @Test
    void addHeadAndAddTailKeepBothDirectionsConsistent() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addTail(2);
        list.addHead(1);
        list.addTail(3);
        assertEquals("null <- 1 <-> 2 <-> 3 -> null", list.toString());
        assertEquals("null <- 3 <- 2 <- 1", backward(list));
        assertEquals(3, list.size());
    }

    @Test
    void removeHeadUntilEmptyClearsTail() {
        DoublyLinkedList list = listOf(1, 2);
        assertEquals(1, list.removeHead());
        assertEquals("null <- 2", backward(list));
        assertEquals(2, list.removeHead());
        assertTrue(list.isEmpty());
        assertThrows(NoSuchElementException.class, list::getTail);

        list.addTail(9);
        assertEquals("null <- 9 -> null", list.toString());
    }

    @Test
    void removeTailCutsNextLink() {
        DoublyLinkedList list = listOf(1, 2, 3);
        assertEquals(3, list.removeTail());
        assertEquals("null <- 1 <-> 2 -> null", list.toString());

        list.addTail(4);
        assertEquals("null <- 1 <-> 2 <-> 4 -> null", list.toString());
        assertEquals("null <- 4 <- 2 <- 1", backward(list));
    }

    @Test
    void removeTailUntilEmptyClearsHead() {
        DoublyLinkedList list = listOf(1);
        assertEquals(1, list.removeTail());
        assertTrue(list.isEmpty());
        assertThrows(NoSuchElementException.class, list::getHead);

        list.addHead(5);
        assertEquals("null <- 5 -> null", list.toString());
    }

    @Test
    void removeOnEmptyListThrows() {
        DoublyLinkedList list = new DoublyLinkedList();
        assertThrows(NoSuchElementException.class, list::removeHead);
        assertThrows(NoSuchElementException.class, list::removeTail);
    }

    @Test
    void indexOfFindsFirstOccurrenceIncludingLastNode() {
        DoublyLinkedList list = listOf(4, 5, 6, 5);
        assertEquals(Optional.of(0), list.indexOf(4));
        assertEquals(Optional.of(1), list.indexOf(5));
        assertEquals(Optional.of(2), list.indexOf(6));
        assertEquals(Optional.empty(), list.indexOf(99));
        assertEquals(Optional.empty(), new DoublyLinkedList().indexOf(1));
    }

    @Test
    void reverseSwapsOrderInBothDirections() {
        DoublyLinkedList list = listOf(1, 2, 3);
        list.reverse();
        assertEquals("null <- 3 <-> 2 <-> 1 -> null", list.toString());
        assertEquals("null <- 1 <- 2 <- 3", backward(list));
        assertEquals(3, list.getHead());
        assertEquals(1, list.getTail());

        list.addTail(0);
        list.addHead(4);
        assertEquals("null <- 4 <-> 3 <-> 2 <-> 1 <-> 0 -> null", list.toString());
        assertEquals("null <- 0 <- 1 <- 2 <- 3 <- 4", backward(list));
    }
}
