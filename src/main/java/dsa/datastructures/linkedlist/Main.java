package dsa.datastructures.linkedlist;

public class Main {

    public static void main(String[] args) {
        testSinglyLinkedList();
        System.out.println();
        testDoublyLinkedList();
    }

    public static void testSinglyLinkedList() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addHead(1);
        list.addHead(2);
        list.addHead(3);
        list.showList(); // 3 -> 2 -> 1 -> null

        System.out.println("Head: " + list.getHead()); // 3
        System.out.println("Tail: " + list.getTail()); // 1

        list.removeHead();
        System.out.println("Head após removeHead: " + list.getHead()); // 2

        list.addTail(4);
        System.out.println("Tail após addTail(4): " + list.getTail()); // 4

        list.removeTail();
        System.out.println("Tail após removeTail: " + list.getTail()); // 1

        list.indexOf(1).ifPresent(index -> System.out.println("Valor 1 no índice " + index)); // 1

        list.addTail(5);
        list.showList();  // 2 -> 1 -> 5 -> null
        list.reverse();
        list.showList();  // 5 -> 1 -> 2 -> null
    }

    public static void testDoublyLinkedList() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addTail(1);
        list.addTail(2);
        list.addTail(3);
        list.showList();         // null <- 1 <-> 2 <-> 3 -> null
        list.showListBackward(); // null <- 3 <- 2 <- 1

        list.removeTail();
        list.addHead(0);
        list.showList();         // null <- 0 <-> 1 <-> 2 -> null

        list.reverse();
        list.showList();         // null <- 2 <-> 1 <-> 0 -> null
        list.showListBackward(); // null <- 0 <- 1 <- 2
    }
}
