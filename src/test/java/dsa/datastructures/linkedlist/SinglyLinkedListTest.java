package dsa.datastructures.linkedlist;

import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class SinglyLinkedListTest {

    private SinglyLinkedList listOf(int... values) {
        SinglyLinkedList list = new SinglyLinkedList();
        for (int value : values) {
            list.addTail(value);
        }
        return list;
    }

    @Test
    void newListIsEmpty() {
        SinglyLinkedList list = new SinglyLinkedList();
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
        assertEquals("null", list.toString());
    }

    @Test
    void singleElementIsHeadAndTailWithoutCycle() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addHead(7);
        assertEquals(7, list.getHead());
        assertEquals(7, list.getTail());
        assertEquals("7 -> null", list.toString());
    }

    @Test
    void addHeadPrepends() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addHead(1);
        list.addHead(2);
        list.addHead(3);
        assertEquals("3 -> 2 -> 1 -> null", list.toString());
        assertEquals(3, list.getHead());
        assertEquals(1, list.getTail());
        assertEquals(3, list.size());
    }

    @Test
    void addTailAppends() {
        SinglyLinkedList list = listOf(1, 2, 3);
        assertEquals("1 -> 2 -> 3 -> null", list.toString());
        assertEquals(1, list.getHead());
        assertEquals(3, list.getTail());
    }

    @Test
    void removeHeadUntilEmptyClearsTail() {
        SinglyLinkedList list = listOf(1, 2);
        assertEquals(1, list.removeHead());
        assertEquals(2, list.getHead());
        assertEquals(2, list.getTail());
        assertEquals(2, list.removeHead());
        assertTrue(list.isEmpty());
        assertThrows(NoSuchElementException.class, list::getTail);

        list.addTail(9);
        assertEquals("9 -> null", list.toString());
    }

    @Test
    void removeTailUpdatesTailAndCutsLink() {
        SinglyLinkedList list = listOf(1, 2, 3);
        assertEquals(3, list.removeTail());
        assertEquals(2, list.getTail());
        assertEquals("1 -> 2 -> null", list.toString());

        list.addTail(4);
        assertEquals("1 -> 2 -> 4 -> null", list.toString());
    }

    @Test
    void removeTailUntilEmptyClearsHead() {
        SinglyLinkedList list = listOf(1);
        assertEquals(1, list.removeTail());
        assertTrue(list.isEmpty());
        assertThrows(NoSuchElementException.class, list::getHead);

        list.addHead(5);
        assertEquals("5 -> null", list.toString());
    }

    @Test
    void removeOnEmptyListThrows() {
        SinglyLinkedList list = new SinglyLinkedList();
        assertThrows(NoSuchElementException.class, list::removeHead);
        assertThrows(NoSuchElementException.class, list::removeTail);
    }

    @Test
    void indexOfFindsFirstOccurrenceIncludingLastNode() {
        SinglyLinkedList list = listOf(4, 5, 6, 5);
        assertEquals(Optional.of(0), list.indexOf(4));
        assertEquals(Optional.of(1), list.indexOf(5));
        assertEquals(Optional.of(2), list.indexOf(6));
        assertEquals(Optional.empty(), list.indexOf(99));
        assertEquals(Optional.empty(), new SinglyLinkedList().indexOf(1));
    }

    @Test
    void reverseSwapsOrderAndHeadTail() {
        SinglyLinkedList list = listOf(1, 2, 3);
        list.reverse();
        assertEquals("3 -> 2 -> 1 -> null", list.toString());
        assertEquals(3, list.getHead());
        assertEquals(1, list.getTail());

        list.addTail(0);
        assertEquals("3 -> 2 -> 1 -> 0 -> null", list.toString());
    }

    @Test
    void reverseEmptyAndSingle() {
        SinglyLinkedList empty = new SinglyLinkedList();
        empty.reverse();
        assertTrue(empty.isEmpty());

        SinglyLinkedList single = listOf(1);
        single.reverse();
        assertEquals("1 -> null", single.toString());
        assertEquals(1, single.getTail());
    }
}
