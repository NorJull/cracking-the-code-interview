package LinkedLists;

import LinkedLists.Single.Node;
/*
* Problem
Given the heads of two singly linked lists, headA and headB, return the node at which the two lists intersect.

If the two linked lists do not intersect, return null.
* */
public class IntersectionNode {

    public static void main(String[] args) {

        Node a = new Node(1);
        a.next = new Node(2);

        Node n = new Node(1);
        n.next = new Node(2);
        n.next.next = a;

        Node m = new Node(1);
        m.next = new Node(2);
        m.next.next = new Node(3);
        m.next.next.next = new Node(4);
        m.next.next.next.next =     a;


       Node.printList(getIntersectionNode(n, m));

    }
    public static Node getIntersectionNode(Node headA, Node headB) {
        int aLength = getLength(headA);
        int bLength = getLength(headB);
        int move = Math.abs(aLength-bLength);

        if(aLength > bLength) {
            for(int i = 0; i < move; i++) {
                headA = headA.next;
            }
        } else if (bLength > aLength) {
            for(int i = 0; i < move; i++) {
                headB = headB.next;
            }
        }
        //1 2 3 4 [1] 2
        //    1 2 [1] 2
        while (headA != headB) {
            headA = headA.next;
            headB = headB.next;
        }

        return headA;

    }


    public static int getLength(Node head) {
        if(head == null)
            return 0;

        Node aux = head;

        int listLength = 1;
        while(aux.next != null) {
            aux = aux.next;
            listLength++;
        }
        return listLength;
    }
}
