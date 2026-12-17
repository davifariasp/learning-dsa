package dsa.algorithms.sorting;

import dsa.datastructures.linkedlist.SinglyLinkedList;
import dsa.datastructures.linkedlist.SinglyNode;

public class MergeSort {

    public static void main(String[] args) {
        SinglyLinkedList sll = new SinglyLinkedList();
        sll.addHead(7);
        sll.addHead(1);
        sll.addHead(3);
        sll.addHead(9);

        SinglyNode middle = sll.findMiddle();

        SinglyNode res = mergeSort(sll.getHeadNode());

    }

    public static SinglyNode mergeSort(SinglyNode head){

        if(head == null || head.getNext() == null){
            return head;
        }

        SinglyNode middle = findMiddle(head);
        SinglyNode afterMiddle = middle.getNext();
        middle.setNext(null);
        SinglyNode left = mergeSort(head);
        SinglyNode right = mergeSort(afterMiddle);

        return merge(left, right);
    }

    public static SinglyNode merge(SinglyNode l1, SinglyNode l2){
        SinglyNode head = new SinglyNode();
        SinglyNode tail = head;

        while (l1 != null && l2 != null){
            if (l1.getValue() < l2.getValue()){
                tail.setNext(l1);
                l1 = l1.getNext();
            } else {
                tail.setNext(l2);
                l2 = l2.getNext();
            }

            tail = tail.getNext();
        }

        if(l1 != null){
            tail.setNext(l1);
        } else {
            tail.setNext(l2);
        }

        return head.getNext();
    }

    public static SinglyNode findMiddle(SinglyNode head){

        if (head == null) {
            return null;
        }

        SinglyNode slow = head;
        SinglyNode fast = head.getNext();

        while(fast != null && fast.getNext() != null){
            slow = slow.getNext();
            fast = fast.getNext().getNext();
        }

        return slow;
    }
}
