package LinkedLists;

/*
* Challenge #15 — Reverse Linked List II
LeetCode #92 · Medium

We are now moving from strings to linked lists. I've selected this challenge to introduce in-place pointer manipulation and partial list reversal.
Problem statement
Given the head of a singly linked list and two integers left and right, where left ≤ right, reverse the nodes from position left to position right, inclusive, and return the head of the modified list.

Positions are 1-indexed.
* */

import LinkedLists.Single.Node;
public class ReverseBetween {

    public static void main(String[] args) {
        Node n = new Node(1);
        n.next = new Node(2);
        n.next.next = new Node(3);
        n.next.next.next = new Node(4);
        n.next.next.next.next =     new Node(5);

        Node r = reverseBetween(n, 3, 5);

        while (r != null) {
            System.out.println(r.data);
            r = r.next;
        }

    }
    public static Node reverseBetween(Node head, int left, int right) {
        Node dummyNode = null;
        Node P1, P2, P3;

        if(left == right)
            return head;

        if(left ==  1) {
            dummyNode = new Node(1);
            dummyNode.next = head;
            P1 = dummyNode;
            P2 = dummyNode.next;
            P3 = dummyNode.next;
        } else {
            //Move the pointer to the starting positions
            P1 = head;
            P2 = head.next;
            P3 = head.next;
            for(int i = 2; i < left; i++) {
                P1 = P1.next;
                P2 = P2.next;
                P3 = P3.next;
            }
        }

        for(int i = 1; i <= right - left; i++){
            P1.next = P2.next;
            P2.next = P2.next.next;
            P1.next.next = P3;
            P3 = P1.next;
        }

        return left == 1 ? P1.next : head;
    }
}
