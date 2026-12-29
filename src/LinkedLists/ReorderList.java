package LinkedLists;

import LinkedLists.Single.Node;

/*
* 1. Problem statement
You are given the head of a singly linked list:

* L1 -> L2 ....Ln-1 -> Ln

Reorder the list into the following form:
L1 -> Ln -> L2 -> Ln-1
*
You must modify the actual node references. You cannot simply modify the values stored in the nodes.
* */
public class ReorderList {
    public static void main(String[] args) {
        Node n = new Node(1);
        n.next = new Node(2);
        n.next.next = new Node(3);
        n.next.next.next = new Node(4);
        n.next.next.next.next =     new Node(5);
        n.next.next.next.next.next =     new Node(6);

        reorderList(n);

        while (n != null) {
            System.out.println(n.data);
            n = n.next;
        }

    }

    public static void reorderList(Node head) {

        //1. Determine the length
        Node aux = head;

        int listLength = 1;
        while(aux.next != null) {
            aux = aux.next;
            listLength++;
        }

        if(listLength < 3)
            return;

        //2. Reverse the second half of the linked-list
        Node prev = null;
        Node current = head;
        Node prevToCurrent = null;
        for(int i = 0; i < listLength / 2; i++) {
            prevToCurrent = current;
            current = current.next;
        }

        while (current != null) {
            Node nextCurrent = current.next;
            current.next = prev;
            prev = current;
            current = nextCurrent;
        }

        prevToCurrent.next = prev;

        // 3. Reorder linked-list
        Node P1 = head;
        Node P2 = head.next;
        Node P3 = prev;

        //Interleaving operations
        for(int i = 0; i < (listLength / 2) - 1; i++) {
            P1.next = P3;
            P3 = P3.next;
            P1.next.next = P2;
            P1 = P2;
            P2 = P2.next;
        }
        //Final linking
        P1.next = P3;

    }

}
